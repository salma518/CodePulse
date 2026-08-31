export interface QuestionHistory {
  id: number;
  questionId: number;

  questionTextAvant: string | null;
  questionTextApres: string | null;

  action: string;

  utilisateurId: number;
  utilisateurNom: string;
  utilisateurPrenom: string;
  utilisateurEmail: string;

  dateAction: string;
}
