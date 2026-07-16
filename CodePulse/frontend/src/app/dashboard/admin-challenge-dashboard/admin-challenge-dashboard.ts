import { Component, OnInit } from '@angular/core';
import {CommonModule, JsonPipe} from '@angular/common';
import { CodingChallenge } from '../../models/coding-challenge';
import { CodingChallengeService } from '../../services/coding-challenge.service';
import { ChangeDetectorRef } from '@angular/core';

@Component({
  selector: 'app-admin-challenge-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './admin-challenge-dashboard.html',
  styleUrl: './admin-challenge-dashboard.css'
})
export class AdminChallengeDashboard implements OnInit {

  challenges: CodingChallenge[] = [];

  loading = true;

  constructor(
    private service: CodingChallengeService,
    private cdr: ChangeDetectorRef
    ){}

  ngOnInit(): void {

    console.log("ADMIN COMPONENT");
    this.loadChallenges();

  }

  loadChallenges(){

    this.service.getAll().subscribe({

      next: (data) => {

        console.log("DATA :", data);
        console.log("TOKEN:", localStorage.getItem("token"));

        this.challenges = data;
        this.loading = false;

        this.cdr.detectChanges();

        console.log("Nombre = ", this.challenges.length);
        console.log("loading =", this.loading);
        console.log("length =", this.challenges.length);
        console.log(this.challenges);

      },

      error: (err) => {

        console.error("ERREUR HTTP :", err);
        console.log("STATUS:", err.status);
        console.log("MESSAGE:", err.error);

        this.loading = false;


      }

    });

  }

}
