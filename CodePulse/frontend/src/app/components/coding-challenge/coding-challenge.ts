import { Component, OnInit } from '@angular/core';
import {CommonModule, JsonPipe} from '@angular/common';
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

  loading: boolean = true;

  errorMessage: string = '';

  constructor(private challengeService: CodingChallengeService) {}

  ngOnInit(): void {

    console.log("CODING COMPONENT");
    this.loadChallenges();

  }

  loadChallenges(): void {

    this.challengeService.getAllChallenges().subscribe({

      next: (data) => {

        console.log('Challenges reçus :', data);

        this.challenges = data;

        this.loading = false;

      },

      error: (error) => {

        console.error(error);

        this.errorMessage = "Impossible de charger les challenges.";

        this.loading = false;

      }

    });

  }

}
