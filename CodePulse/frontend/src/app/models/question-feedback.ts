export interface QuestionFeedback{

  id:number;

  libelle:string;

  type:string;

  obligatoire:boolean;

  archived: boolean;

  deletable?: boolean;

}
