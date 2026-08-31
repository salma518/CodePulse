import {FeedbackAnswer} from "./feedback-answer";

export interface FeedbackDetail{

  id:number;

  candidat:string;

  email:string;

  challenge:string;

  noteGlobale:number;

  commentaire:string;

  statut:string;

  createdAt:string;

  reponses:FeedbackAnswer[];

}
