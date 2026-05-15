package Hashset_Treset;
import java.util.HashSet;
import java.util.TreeSet;
public class main2 {
	public static void main(String[] args) {
	HashSet<String>matiers = new HashSet<>();
	matiers.add("physique");
	matiers.add("mathemematique");
	matiers.add("informatique");
	matiers.add("java");
	matiers.add("physique");
	System.out.println("verifiction des doublon");
	System.out.println(matiers);
	System.out.println("affishage des matiers");
	for(String m : matiers) {
		System.out.println(m);
	}
	TreeSet<String>tree = new TreeSet<>(matiers);
	System.out.println("treeSet trier");
	for (String m:tree) {
		System.out.println(m);
	}
	}
	

}
