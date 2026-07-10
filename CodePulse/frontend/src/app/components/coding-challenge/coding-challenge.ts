import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CodingChallenge } from '../../models/coding-challenge';
import { CodingChallengeService } from '../../services/coding-challenge.service';

@Component({
  selector: 'app-coding-challenge',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './coding-challenge.html',
  styleUrl: './coding-challenge.css'
})
export class CodingChallengeComponent implements OnInit {

  challenges: CodingChallenge[] = [];

  constructor(private service: CodingChallengeService) {}

  ngOnInit(): void {

    this.service.getAll().subscribe({

      next: (data) => {

        console.log(data);

        this.challenges = data;

      },

      error: (err) => {

        console.error(err);

      }

    });




  }
}
