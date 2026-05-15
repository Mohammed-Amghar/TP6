package ArrayList;
import java.util.*;
public class Etudian {
    protected int id ;
	protected String nom;
    protected double moyenne;
    public Etudian(int id , String nom , double moyenne ) {
    	this.id = id ;
    	this.nom = nom;
    	this.moyenne = moyenne;
    }
    public String toString() {
        return "id : " + id +
               "  nom : " + nom +
               "  moyenne : " + moyenne;
    } 
}
