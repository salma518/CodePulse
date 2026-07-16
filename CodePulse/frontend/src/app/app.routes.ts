import { Routes } from '@angular/router';
import {Login} from './auth/login/login';
import {Register} from './auth/register/register';
import {authGuard} from './auth/auth-guard';

import {ManagerDashboardComponent} from './dashboard/manager-dashboard/manager-dashboard';
import {CodingChallengeComponent} from './components/coding-challenge/coding-challenge';
import {CandidatDashboard} from './dashboard/candidat-dashboard/candidat-dashboard';
import {CollaborateurDashboard} from './dashboard/collaborateur-dashboard/collaborateur-dashboard';
import {AdminChallengeDashboard} from './dashboard/admin-challenge-dashboard/admin-challenge-dashboard';
import {AdminFeedbackDashboard} from './dashboard/admin-feedback-dashboard/admin-feedback-dashboard';
import {FeedbackComponent} from './components/feedback/feedback';

export const routes: Routes = [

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
    path: 'manager-dashboard',
    component: ManagerDashboardComponent
  },

  {
    path: 'candidat-dashboard',
    component: CandidatDashboard
  },

  {
    path: 'collaborateur-dashboard',
    component: CollaborateurDashboard
  },

  {
    path: 'admin-challenge-dashboard',
    component: AdminChallengeDashboard
  },

  {
    path: 'feedback/:challengeId',
    component: FeedbackComponent,
    canActivate:[authGuard]
  }

];
