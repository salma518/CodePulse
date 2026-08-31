import { Routes } from '@angular/router';
import {Login} from './auth/login/login';
import {Register} from './auth/register/register';
import {authGuard} from './auth/auth-guard';

import {ManagerDashboardComponent} from './dashboard/manager-dashboard/manager-dashboard';
import {CodingChallengeComponent} from './components/coding-challenge/coding-challenge';
import {CandidatDashboardComponent} from './dashboard/candidat-dashboard/candidat-dashboard';
import {CollaborateurDashboard} from './dashboard/collaborateur-dashboard/collaborateur-dashboard';
import {AdminDashboardComponent} from './dashboard/admin-challenge-dashboard/admin-challenge-dashboard';
import {FeedbackComponent} from './components/feedback/feedback';
import {
  AdminFeedbackDashboardComponent
} from './dashboard/admin-feedback-dashboard/admin-feedback';
import {ManagerFeedbacksComponent} from './pages/manager-feedbacks/manager-feedbacks';
import {ManagerCandidatsComponent} from './pages/manager-candidats/manager-candidats';
import {ManagerFeedbackDetailComponent} from './pages/manager-feedback-detail/manager-feedback-detail';
import {
  ManagerCandidatFeedbacksComponent
} from './pages/manager-candidat-feedbacks/manager-candidat-feedbacks';
import {CandidatFeedbacksComponent} from './pages/candidat-feedbacks/candidat-feedbacks';
import {CandidatFeedbackDetailComponent} from './pages/candidat-feedback-detail/candidat-feedback-detail';
import {CandidatNotificationsComponent} from './pages/candidat-notifications/candidat-notifications';
import {CandidatProfileComponent} from './pages/candidat-profile/candidat-profile';
import {AdminChallengeComponent} from './pages/adminC-challenges/admin-challenges';
import {AdminFeedbackComponent} from './pages/adminC-feedbacks/admin-feedbacks';
import {AdminUsersComponent} from './pages/adminC-users/admin-users';
import {CreatePasswordComponent} from './auth/create-password/create-password';
import {AdminFQuestionsComponent} from './pages/adminF-questions/admin-f-questions';
import {AdminFIntegrationComponent} from './pages/adminF-integration/admin-f-integration';
import {AdminFFeedbacksComponent} from './pages/adminF-feedbacks/admin-f-feedbacks';
import {AdminFDashboardComponent} from './pages/adminF-dashboard/admin-f-dashboard';
import {ManagerDashboardPageComponent} from './pages/manager-dashboard-page/manager-dashboard-page';
import {ResponsableDashboardPageComponent} from './pages/responsable-dashboard-page/responsable-dashboard-page';




export const routes: Routes = [

  {
    path:'create-password',
    component:CreatePasswordComponent
  },

  {
    path:'',
    component:Login
  },

  {
    path:'login',
    component:Login
  },

  {
    path:'register',
    component:Register
  },



  {
    path: 'manager',
    component: ManagerDashboardComponent,
    canActivate: [authGuard],

    children: [

      {
        path: '',
        redirectTo: 'dashboard',
        pathMatch: 'full'
      },

      {
        path: 'dashboard',
        component: ManagerDashboardPageComponent
      },

      {
        path: 'feedbacks',
        component: ManagerFeedbacksComponent
      },

      {
        path: 'feedbacks/:id',
        component: ManagerFeedbackDetailComponent
      },

      {
        path: 'candidats',
        component: ManagerCandidatsComponent
      },

      {
        path: 'candidats/:id/feedbacks',
        component: ManagerCandidatFeedbacksComponent
      },

    ]
  },



  {
    path: 'candidat',
    component: CandidatDashboardComponent,
    canActivate: [authGuard],
    children: [

      {
        path: '',
        redirectTo: 'feedbacks',
        pathMatch: 'full'
      },

      {
        path: 'feedbacks',
        component: CandidatFeedbacksComponent
      },

      {
        path: 'feedback/:id',
        component: CandidatFeedbackDetailComponent
      },

      {
        path: 'notifications',
        component: CandidatNotificationsComponent
      },

      {
        path: 'profile',
        component: CandidatProfileComponent
      }

    ]
  },


  {
    path: 'collaborateur-dashboard',
    component: CollaborateurDashboard,
    canActivate:[authGuard]
  },

  {
    path: 'admin',
    component: AdminDashboardComponent,
    canActivate: [authGuard],
    children: [

      {
        path:'',
        redirectTo:'challenges',
        pathMatch:'full'
      },

      {
        path:'challenges',
        component:AdminChallengeComponent
      },

      {
        path:'feedbacks',
        component:AdminFeedbackComponent
      },
      {
        path:'users',
        component:AdminUsersComponent
      }

    ]
  },

  {
    path: 'feedback/:challengeId',
    component: FeedbackComponent,
    canActivate:[authGuard]
  },

  {
    path: 'admin-feedback',

    component: AdminFeedbackDashboardComponent,

    children: [

      {
        path: '',
        component: AdminFDashboardComponent
      },

      {
        path: 'questions',
        component: AdminFQuestionsComponent
      },

      {
        path: 'feedbacks',
        component: AdminFFeedbacksComponent
      },

      {
        path: 'integration',
        component: AdminFIntegrationComponent
      }

    ]

  },

  {

    path: 'responsable',

    loadComponent: () =>

      import(

        './pages/responsable-dashboard-page/responsable-dashboard-page'

        ).then(

        m => m.ResponsableDashboardPageComponent

      ),

    children: [

      {

        path: '',

        redirectTo: 'dashboard',

        pathMatch: 'full'

      },

      {

        path: 'dashboard',

        loadComponent: () =>

          import(

            './dashboard/responsable-dashboard/responsable-dashboard'

            ).then(

            m => m.ResponsableDashboardComponent

          )

      },

      {

        path: 'users',

        loadComponent: () =>

          import(

            './pages/responsable-users/responsable-users'

            ).then(

            m => m.ResponsableUsersComponent

          )

      },

      {

        path: 'question-history',

        loadComponent: () =>

          import(

            './pages/responsable-question-history/responsable-question-history'

            ).then(

            m => m.ResponsableQuestionHistoryComponent

          )

      }

    ]

  }


];
