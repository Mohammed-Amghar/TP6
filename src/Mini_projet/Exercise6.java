package Mini_projet;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
public class Exercise6 {
	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Livre> livres = new ArrayList<>();
    livres.add(new Livre("978-0-13-468599-1","learn java","Ali",2026));
    livres.add(new Livre("978-2-07-036822-8","html","Sara",2026));
    livres.add(new Livre("979-10-90636-07-1","React-Native","yassine",2026));
    livres.add(new Livre("978-1-491-94728-6","learn c","Younes",2026));
    HashSet<String>categories = new HashSet<>();
    categories.add("lunguage Programmation");
    categories.add("programation");
    categories.add("balisage");
    categories.add("Framework");
    HashMap<String,String>emprunts = new HashMap<>();
    emprunts.put("mohammed", "java");
    emprunts.put("ilyas", "html");
    emprunts.put("rashid","learn c");
    System.out.println("les listes des livres :");
    for (Livre l : livres) {
    	System.out.println(l);
    }
    System.out.println("donner le nom de livres a chercher :");
    String liv_chercher = sc.nextLine();
    boolean trouve = false;
    for (Livre l : livres ) {
    	if (l.Titre.equals(liv_chercher)) {
    		trouve = true;
    	}
    }
    if(trouve) {
    	System.out.println("le livre est trouve ");
    }
    else {
    	System.out.println("n'est pas trouver");
    }
    System.out.println("donner le titre de livres a supprimer :");
    String liv_sup = sc.nextLine();
    boolean trouv = false;
    for (Livre l : livres ) {
    	if (l.Titre.equals(liv_sup)) {
    	livres.remove(l);
    	trouv = true ;
    	break;
    	}
    }
    if (trouv) {
    	System.out.println ("le livres est supprimer");
    }
    else {
    	System.out.println("le livres introuvble !");
    }
    System.out.println("les listes de livres disponiples ");
    for (Livre l : livres ) {
    	System.out.println(l);
    }   
	}
}
