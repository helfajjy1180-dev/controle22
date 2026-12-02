package ma.project.entities;

public class Location implements Identifiable {
private int id ;
private int nbJours;
private Client client ;
private Vehicule vehicule ;

public Location(int id, int nbJours, Client client, Vehicule vehicule) {
	
	this.id = id;
	this.nbJours = nbJours;
	this.client = client;
	this.vehicule = vehicule;
	
}


@Override
public String toString() {
	return "Location [id=" + id + ", nbJours=" + nbJours + ", client=" + client + ", vehicule=" + vehicule + "]";
}

public double calculerMontant() {
    return vehicule.calculerCout(nbJours);
}
public int getId() {
    return id;
}


@Override
public int grtId() {
	// TODO Auto-generated method stub
	return 0;
}


@Override
public void setId(int id) {
	// TODO Auto-generated method stub
	
}
}

