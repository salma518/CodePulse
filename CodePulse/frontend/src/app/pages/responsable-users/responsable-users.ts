import {
  Component,
  OnInit,
  inject, ChangeDetectorRef
} from '@angular/core';

import {PaginationComponent} from '../../components/pagination/pagination';

import {
  CommonModule
} from '@angular/common';

import {
  FormBuilder,
  FormsModule,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';

import {
  ResponsableService
} from '../../services/responsable.service';

import {
  Utilisateur
} from '../../models/utilisateur';

import {
  Page
} from '../../models/Page';

@Component({
  selector: 'app-responsable-users',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    PaginationComponent
  ],
  templateUrl: './responsable-users.html',
  styleUrl: './responsable-users.css'
})
export class ResponsableUsersComponent
  implements OnInit {

  private readonly service =
    inject(ResponsableService);

  private readonly fb =
    inject(FormBuilder);

  users: Utilisateur[] = [];

  page = 0;

  size = 5;

  totalPages = 0;

  totalElements = 0;

  search = '';

  selectedRole = '';
  selectedStatus = '';

  loading = false;

  actionLoadingId: number | null = null;

  error = '';

  successMessage = '';

  showModal = false;

  editingUser: Utilisateur | null = null;

  saving = false;

  modalError = '';

  showArchived = false;



  userForm = this.fb.nonNullable.group({

    nom: [
      '',
      [
        Validators.required,
        Validators.minLength(2)
      ]
    ],

    prenom: [
      '',
      [
        Validators.required,
        Validators.minLength(2)
      ]
    ],

    email: [
      '',
      [
        Validators.required,
        Validators.email
      ]
    ],

    role: [
      'MANAGER_RH',
      [
        Validators.required
      ]
    ]

  });

  constructor(
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {

    this.loading = true;
    this.error = '';

    this.service
      .getUsers(
        this.page,
        this.size,
        this.search,
        this.selectedRole || undefined,
        this.selectedStatus === ''
        ? undefined
        : this.selectedStatus === 'true'
      )
      .subscribe({

        next: (
          response: Page<Utilisateur>
        ) => {

          this.users =
            response.content;

          this.totalPages =
            response.totalPages;

          this.totalElements =
            response.totalElements;

          this.loading = false;
          this.cdr.detectChanges();
        },

        error: error => {

          console.error(
            'Erreur utilisateurs',
            error
          );

          this.error =
            'Impossible de charger les utilisateurs.';

          this.loading = false;
        }

      });
  }

  onSearch(): void {

    this.page = 0;

    if (this.showArchived) {
      this.loadArchivedUsers();
    } else {
      this.loadUsers();
    }
  }

  onRoleChange(): void {

    this.page = 0;

    if (this.showArchived) {
      this.loadArchivedUsers();
    } else {
      this.loadUsers();
    }
  }

  onStatusChange(): void {
    this.page = 0;
    if (this.showArchived) {
      this.loadArchivedUsers();
    } else {
      this.loadUsers();
    }
  }

  goToPage(page: number): void {

    if (
      page < 0 ||
      page >= this.totalPages
    ) {
      return;
    }

    this.page = page;

    if (this.showArchived) {
      this.loadArchivedUsers();
    } else {
      this.loadUsers();
    }
  }


  changeSize(size: number): void {

    this.size = size;
    this.page = 0;

    if (this.showArchived) {
      this.loadArchivedUsers();
    } else {
      this.loadUsers();
    }
  }

  isActive(user: Utilisateur): boolean {
    const candidate =
      user as Utilisateur & {
        enabled?: boolean;
        actif?: boolean;
      };

    return Boolean(
      candidate.enabled ??
      candidate.actif
    );
  }

  openCreateModal(): void {

    this.editingUser = null;

    this.modalError = '';

    this.userForm.reset({
      nom: '',
      prenom: '',
      email: '',
      role: 'MANAGER_RH'
    });

    this.showModal = true;
  }

  openEditModal(user: Utilisateur): void {

    this.editingUser = user;

    this.modalError = '';

    this.userForm.reset({
      nom: user.nom || '',
      prenom: user.prenom || '',
      email: user.email || '',
      role: user.role || 'MANAGER_RH'
    });

    this.showModal = true;
  }

  closeModal(): void {

    if (this.saving) {
      return;
    }

    this.showModal = false;

    this.editingUser = null;

    this.modalError = '';
  }

  saveUser(): void {

    this.userForm.markAllAsTouched();

    if (this.userForm.invalid) {
      return;
    }

    this.saving = true;

    this.modalError = '';

    const value =
      this.userForm.getRawValue();

    if (this.editingUser) {
      const updatedUser = {
        ...this.editingUser,
        nom: value.nom,
        prenom: value.prenom,
        role: value.role
      };

      this.service
        .updateUser(
          this.editingUser.id,
          updatedUser as Utilisateur
        )
        .subscribe({

          next: () => {

            this.saving = false;

            this.showModal = false;

            this.successMessage =
              'Utilisateur modifié avec succès.';

            this.loadUsers();

            this.clearSuccessMessage();
          },

          error: error => {

            console.error(
              'Erreur modification utilisateur',
              error
            );

            this.modalError =
              this.extractError(
                error,
                'Impossible de modifier l’utilisateur.'
              );

            this.saving = false;
          }

        });

      return;
    }
    this.service
      .createUser({
        nom: value.nom,
        prenom: value.prenom,
        email: value.email,
        role: value.role
      })
      .subscribe({

        next: () => {

          this.saving = false;

          this.showModal = false;

          this.successMessage =
            'Utilisateur créé. Un email d’activation lui a été envoyé.';

          this.loadUsers();

          this.clearSuccessMessage();
        },

        error: error => {

          console.error(
            'Erreur création utilisateur',
            error
          );

          this.modalError =
            this.extractError(
              error,
              'Impossible de créer l’utilisateur.'
            );

          this.saving = false;
        }

      });
  }

  toggleActivation(
    user: Utilisateur
  ): void {

    if (user.role === 'RESPONSABLE') {
      return;
    }

    const active =
      this.isActive(user);

    const action =
      active
        ? 'désactiver'
        : 'activer';

    const confirmed =
      window.confirm(
        `Voulez-vous vraiment ${action} ${user.prenom} ${user.nom} ?`
      );

    if (!confirmed) {
      return;
    }

    this.actionLoadingId =
      user.id;

    this.service
      .toggleActivation(user.id)
      .subscribe({

        next: () => {

          this.actionLoadingId = null;

          this.successMessage =
            active
              ? 'Utilisateur désactivé.'
              : 'Utilisateur activé.';
          this.loadUsers();

          this.clearSuccessMessage();
        },

        error: error => {

          console.error(
            'Erreur activation',
            error
          );

          this.actionLoadingId = null;

          this.error =
            this.extractError(
              error,
              'Impossible de modifier le statut.'
            );
        }

      });
  }

  deleteUser(
    user: Utilisateur
  ): void {

    const confirmed =
      window.confirm(
        `Supprimer définitivement ${user.prenom} ${user.nom} ?`
      );

    if (!confirmed) {
      return;
    }

    this.actionLoadingId =
      user.id;
    this.service
      .deleteUser(user.id)
      .subscribe({

        next: () => {

          this.actionLoadingId = null;

          this.successMessage =
            'Utilisateur supprimé.';

          if (
            this.users.length === 1 &&
            this.page > 0
          ) {
            this.page--;
          }

          this.loadUsers();

          this.clearSuccessMessage();
        },

        error: error => {

          console.error(
            'Erreur suppression',
            error
          );

          this.actionLoadingId = null;

          this.error =
            this.extractError(
              error,
              'Impossible de supprimer l’utilisateur.'
            );
        }

      });
  }


  archiveUser(
    user: Utilisateur
  ): void {

    if (user.role === 'RESPONSABLE') {
      return;
    }

    const confirmed =
      window.confirm(
        `Voulez-vous vraiment archiver ${user.prenom} ${user.nom} ?`
      );

    if (!confirmed) {
      return;
    }

    this.actionLoadingId = user.id;

    this.service
      .archiveUser(user.id)
      .subscribe({

        next: () => {

          this.actionLoadingId = null;

          this.successMessage =
            'Utilisateur archivé avec succès.';

          if (
            this.users.length === 1 &&
            this.page > 0
          ) {
            this.page--;
          }

          this.loadUsers();

          this.clearSuccessMessage();
        },

        error: error => {

          console.error(
            'Erreur archivage utilisateur',
            error
          );

          this.actionLoadingId = null;

          this.error =
            this.extractError(
              error,
              'Impossible d’archiver l’utilisateur.'
            );
        }

      });
  }

  formatRole(role: string): string {

    const roles: Record<string, string> = {

      CANDIDAT: 'Candidat',

      MANAGER_RH: 'Manager RH',

      ADMIN_FEEDBACK: 'Admin Feedback',

      ADMIN_CHALLENGE: 'Admin Challenge',

      RESPONSABLE: 'Responsable',

      COLLABORATEUR: 'Collaborateur'

    };

    return roles[role] || role;
  }

  private extractError(
    error: any,
    fallback: string
  ): string {

    return (
      error?.error?.message ||
      error?.error?.error ||
      error?.message ||
      fallback
    );
  }

  private clearSuccessMessage(): void {

    setTimeout(() => {

      this.successMessage = '';

    }, 4000);
  }

  showArchivedUsers(): void {
    this.showArchived = true;

    this.page = 0;
    this.search = '';
    this.selectedRole = '';
    this.selectedStatus = '';

    this.loadArchivedUsers();

  }

  showActiveUsers(): void {
    this.showArchived = false;

    this.page = 0;
    this.search = '';
    this.selectedRole = '';
    this.selectedStatus = '';

    this.loadUsers();
  }

  loadArchivedUsers(): void {

    this.loading = true;
    this.error = '';

    this.service
      .getArchivedUsers(
        this.page,
        this.size,
        this.search,
        this.selectedRole || undefined
      )
      .subscribe({

        next: (response) => {

          this.users = response.content;

          this.totalPages =
            response.totalPages;

          this.totalElements =
            response.totalElements;

          this.loading = false;

          this.cdr.detectChanges();
        },

        error: error => {

          console.error(
            'Erreur utilisateurs archivés',
            error
          );

          this.error =
            'Impossible de charger les utilisateurs archivés.';

          this.loading = false;
        }
      });
  }

  restoreUser(user: Utilisateur): void {

    const confirmed = window.confirm(
      `Voulez-vous vraiment restaurer ${user.prenom} ${user.nom} ?`
    );

    if (!confirmed) {
      return;
    }

    this.actionLoadingId = user.id;

    this.service.restoreUser(user.id).subscribe({

      next: () => {

        this.actionLoadingId = null;

        this.successMessage =
          'Utilisateur restauré avec succès.';

        this.loadArchivedUsers();

        this.clearSuccessMessage();
      },

      error: error => {

        console.error(
          'Erreur restauration utilisateur',
          error
        );

        this.actionLoadingId = null;

        this.error = this.extractError(
          error,
          'Impossible de restaurer l’utilisateur.'
        );
      }

    });
  }
}
