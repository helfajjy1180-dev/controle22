package ma.project.entities;

public abstract class Vehicule  implements Identifiable{
 

 private int id ;
 private String marque;
 private double trifjournalier;
 private String immatricule;
 private boolean disponible ;
 
 
 

 public Vehicule(int id, String marque, double trifjournalier, String immatricule, boolean disponible) {
	this.id = id;
	this.marque = marque;
	this.trifjournalier = trifjournalier;
	this.immatricule = immatricule;
	this.disponible = disponible;
}
 public abstract double  calculerCout(int jours);
 
 public void afficherDetails() {
     System.out.println("marque : " + marque);
     System.out.println("immatriculation: " + immatricule);
     System.out.println("tarifkm : " + trifjournalier);
     System.out.println("la disponibilite : " + disponible);

 }
 
 @Override
 public String toString() {
 	return "Vehicule [id=" + id + ", marque=" + marque + ", trifjournalier=" + trifjournalier + "]";
 }
}
