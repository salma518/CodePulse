export interface CodingChallenge {
  id: number;
  titre: string;
  description: string;
  tag: string;
  duree: number;
  codeUrl: string;
  parameter: boolean;
  score?: number;
  dateCompletion: string;


}
