package HashMap;
import java.util.HashMap;
import java.util.Scanner;
public class main3_Hash {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashMap<String, Double> notes = new HashMap<>();
		 notes.put("Ali", 14.5);
	     notes.put("Sara", 18.0);
	     notes.put("Yassine", 12.5);
	     notes.put("Salma", 16.0);
	     System.out.println("les notes");
	     for (String nom : notes.keySet()) {
	    	 System.out.println(nom + ":"+notes.get(nom));
	     }
	     System.out.println("Donner le nom à rechercher : ");
	     String recherche = sc.nextLine();
	        if (notes.containsKey(recherche)) {
	            System.out.println("La note est : "+ notes.get(recherche));         
	        }
	        else {
	            System.out.println("Etudiant introuvable");
	        }
	        System.out.println("Donner le nom à modifier : ");
	        String nomModifier = sc.nextLine();
	        if (notes.containsKey(nomModifier)) {
	            System.out.println("Nouvelle note : ");
	            double nouvelleNote = sc.nextDouble();
	            notes.put(nomModifier, nouvelleNote);
	            System.out.println("Note modifiée");
	        }
	        else {
	            System.out.println("Etudiant introuvable");
	        }
	        sc.nextLine();
	        System.out.println("la liste apres modification :");
	        for (String nom : notes.keySet()) {
		    	 System.out.println(nom + ":"+notes.get(nom));
	        }
	        System.out.println("nDonner le nom à supprimer : ");
	        String supprimer = sc.nextLine();
	        if (notes.containsKey(supprimer)) {
	            notes.remove(supprimer);
	            System.out.println("Etudiant supprimé");
	        }
	        else {
	            System.out.println("Etudiant introuvable");
	        }
	        System.out.println("la liste apres suppression :");
	        for (String nom : notes.keySet()) {
		    	 System.out.println(nom + ":"+notes.get(nom));
		    }
	        double somme = 0;
	        for (double note : notes.values()) {
	            somme += note;
	        }
	        double moyenne = somme / notes.size();
	        System.out.println("\nMoyenne générale : " + moyenne);
	        sc.close(); 
	}
}
