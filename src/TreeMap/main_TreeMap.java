package TreeMap;
import java.util.TreeMap;
public class main_TreeMap {
	public static void main(String[] args) {
		TreeMap<Integer,String>etudiants = new TreeMap<>();
		etudiants.put(101, "Ali");
        etudiants.put(120, "Sara");
        etudiants.put(99, "Yassine");
        etudiants.put(150, "Salma");
        System.out.println(" la liste trier :");
        for (Integer numero : etudiants.keySet()) {
        	System.out.println(numero + ":"+etudiants.get(numero));
        }
        System.out.println("l premeir element est :");
        System.out.println(etudiants.firstKey()+":"+etudiants.get(etudiants.firstKey()));
        System.out.println("le dernier element est :");
        System.out.println(etudiants.lastKey()+":"+etudiants.get(etudiants.lastKey()));
        System.out.println("les etudian ayant u numero superieur a 100");
        for (Integer numero : etudiants.keySet()) {
        	if (numero > 100) {
        		System.out.println(numero + " :"+etudiants.get(numero));
        	}
        }
	}

}
