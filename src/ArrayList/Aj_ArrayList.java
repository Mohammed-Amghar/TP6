package ArrayList;
import java.util.*;
import java.util.Scanner;
public class Aj_ArrayList {
	public static void main(String[]args) {
	Scanner sc = new Scanner(System.in);
    ArrayList<Etudian>liste = new ArrayList<>();
    liste.add(new Etudian(7 , "Ali" , 16));
    liste.add(new Etudian(8 , "yassin" , 18));
    liste.add(new Etudian(9 , "younes" , 19));
    liste.add(new Etudian(10 , "mohammed" , 20));
    liste.add(new Etudian(11, "ilyas" , 17));
    for (Etudian e : liste) {
		System.out.println(e);
	}
    String nom_reshercher;
    System.out.println("donner le nom a reshercher : ");
    nom_reshercher = sc.nextLine();
    boolean estTrouve = false;
    for (Etudian e : liste) {
    	if (e.nom.equals(nom_reshercher)) {
    	   estTrouve = true ;
    	}
    	else {
    		estTrouve = false ;
    	}
    	if(estTrouve) {
    		System.out.println("le nom est trouve ");
    	}
    	else {
    		System.out.println("le nom n'est pas trouver");
    	}
    }
    System.out.println("donner l'id de liste a supprimer : ");
    int id_supprimer = sc.nextInt();
    boolean supprime = false;
    for (Etudian e : liste ) {
        if (e.id == id_supprimer ) {
            liste.remove(e);
            supprime = true;
            break;
        }
    }
    if(supprime) {
        System.out.println("la liste qui contient cette id est supprimée ");
    }
    else {
        System.out.println("id introuvable");
    }
    System.out.println("la liste apres suppression");
    for (Etudian e : liste ) {
        System.out.println(e);
    }
    Collections.sort(liste, Comparator.comparingDouble(e -> e.moyenne));
    System.out.println("Liste triée :");
    for (Etudian e : liste ) {
    	System.out.println(e);
    }
    Etudian meilleur_moy = liste.get(0);
    for (Etudian e : liste) {
    	if (e.moyenne > meilleur_moy.moyenne) {
    		meilleur_moy = e;
    	}
    }
    System.out.println("l'etudian ayant le meilleur moyenne est : ");
    System.out.println(meilleur_moy);
	}
}

	
