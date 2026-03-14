package Loc;

import java.time.LocalDateTime;


public class loc {

	    long idLocation;
	    LocalDateTime dateDebut;
	    LocalDateTime dateFin;
	    double prixTotal;
	    long idClient;
	    long idVehicule;
	    String statut;

	    public loc(long idLocation, LocalDateTime dateDebut, LocalDateTime dateFin,
	               double prixTotal, long idClient, long idVehicule, String statut) {

	        this.idLocation = idLocation;
	        this.dateDebut = dateDebut;
	        this.dateFin = dateFin;
	        this.prixTotal = prixTotal;
	        this.idClient = idClient;
	        this.idVehicule = idVehicule;
	        this.statut = statut;
	    }

	    @Override
	    public String toString() {
	        return "objet de classe loc [idLocation=" + idLocation
	                + ", dateDebut=" + dateDebut
	                + ", dateFin=" + dateFin
	                + ", prixTotal=" + prixTotal
	                + ", idClient=" + idClient
	                + ", idVehicule=" + idVehicule
	                + ", statut=" + statut + "]";
	    }
	}
