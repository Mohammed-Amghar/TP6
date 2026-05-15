package LinkedList;
import java.util.*;
public class Main {
	public static void main(String[] args) {
		LinkedList<Client> file = new LinkedList<>();
		 file.add(new Client(1, "Ali"));
	     file.add(new Client(2, "Sara"));
	     file.add(new Client(3, "Youssef"));
	     for (Client c : file) {
	    	 System.out.println(c);
	     }
	     Client premier = file.removeFirst();
	     System.out.println("client servi");
	     System.out.println(premier);
	     file.addLast(new Client(4 , "ibrahym"));
	     System.out.println("client en tete :");
	     System.out.println(file.getFirst());
	     System.out.println("l'affishage de la liste ");
	     for (Client c : file) {
	    	 System.out.println(c);
	     }

	}

}
