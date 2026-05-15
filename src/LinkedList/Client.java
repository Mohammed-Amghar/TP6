package LinkedList;
import java.util.LinkedList;
public class Client {
	protected int numero;
	protected String nom ;
	public Client(int numero , String nom) {
		this.nom = nom;
		this.numero = numero ;
	}
	 public String toString() {
	        return "Numero : " + numero +"  Nom : " + nom;                                  
	    }
}
