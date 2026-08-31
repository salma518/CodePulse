import { Feedback } from "./feedback";

export interface FeedbackDashboard {

  totalFeedbacks: number;

  moyenneNotes: number;

  feedbacksSemaine: number;

  tauxReponse: number;

  nbSoumis: number;

  nbBrouillons: number;

  evolutionLabels: string[];

  evolutionValues: number[];

  derniersFeedbacks: Feedback[];

}
