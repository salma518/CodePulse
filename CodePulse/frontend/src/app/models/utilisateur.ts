export interface Utilisateur{
  id : number;
  nom: string;
  prenom: string;
  email: string;
  role: string;
  totalChallenges?:number;
  totalFeedbacks?:number;
  moyenneFeedbacks?:number;
  dernierChallenge?:number;
  performance?:number;
  actif:boolean;
}
