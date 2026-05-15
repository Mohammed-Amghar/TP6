package Mini_projet;
public class Livre {
  String ISBN;
  String Titre;
  String auteur;
  int Annee;
  public Livre(String ISBN , String Titre , String auteur , int Annee) {
	  this.ISBN = ISBN;
	  this.Titre = Titre;
	  this.auteur = auteur;
	  this.Annee = Annee;
  }
  public String toString() {
      return "ISBN : " + ISBN+ " Titre : " + Titre+ " Auteur : " + auteur + " Année : " + Annee;
  }
  }
	

