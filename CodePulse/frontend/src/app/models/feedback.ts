import {ReponseFeedback} from './reponse-feedback';

export interface Feedback{
  id?: number;
  noteGlobale: number;
  commentaire: string;
  createdAt?: string;
  candidat?: string;
  email?: string;
  statut: string;
  challengeId: number;
  challenge?: string;
  reponses:ReponseFeedback[];
}
