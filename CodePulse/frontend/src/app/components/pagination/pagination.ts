import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-pagination',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './pagination.html',
  styleUrls: ['./pagination.css']
})
export class PaginationComponent {

  @Input() page = 0;

  @Input() size = 5;

  @Input() totalPages = 0;

  @Input() totalElements = 0;

  @Output() pageChange = new EventEmitter<number>();

  @Output() sizeChange = new EventEmitter<number>();

  previous() {

    if (this.page > 0) {

      this.pageChange.emit(this.page - 1);

    }

  }

  next() {

    if (this.page < this.totalPages - 1) {

      this.pageChange.emit(this.page + 1);

    }

  }

  goTo(page: number) {

    this.pageChange.emit(page);

  }

  changeSize(event: Event) {

    const value = Number(
      (event.target as HTMLSelectElement).value
    );

    this.sizeChange.emit(value);

  }

  pages(): number[] {

    return Array.from(
      { length: this.totalPages },
      (_, i) => i
    );

  }

  get startItem(): number {

    if (this.totalElements === 0) {

      return 0;

    }

    return this.page * this.size + 1;

  }

  get endItem(): number {

    return Math.min(

      (this.page + 1) * this.size,

      this.totalElements

    );

  }

}
