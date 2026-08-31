import { Feedback } from './feedback';

export interface Dashboard {
  totalCandidats: number;
  totalChallenges: number;
  totalFeedbacks: number;
  moyenneFeedback:number;
  moyenneScore: number;
  challengesTermines: number;
  challengesEnCours: number;
  challengesNonSoumis: number;
  latestFeedbacks: Feedback[];
  feedbackLabels: string[];
  feedbackValues: number[];


}
