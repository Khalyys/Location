package Loc;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;


public class loc_connect_end {

	    static ArrayList<loc> locationListe = new ArrayList<>();

	    public static void main(String[] args) {

	        System.out.println("********recupération des datas de la base mysql***");
	        System.out.println("/*********recupération des datas de la base mysql**/");
	        System.out.println("connection a mysql khalys_location");

	        Connection cn = null;
	        Statement st = null;
	        ResultSet rs = null;

	        try {
	            // paramètres connexion MySQL 
	            String url = "jdbc:mysql://localhost:3306/khalys_location?useSSL=false&serverTimezone=UTC";
	            String login = "root";
	            String passwd = "";

	            // Etape 1 : Chargement du driver
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            // Etape 2 : récupération de la connexion
	            cn = DriverManager.getConnection(url, login, passwd);

	            // Etape 3 : Création d'un statement
	            st = cn.createStatement();

	            String sql = "SELECT * FROM location";

	            // Etape 4 : exécution requête
	            rs = st.executeQuery(sql);

	            while (rs.next()) {

	                long idLocation = rs.getLong("id_location");

	                Timestamp tsDebut = rs.getTimestamp("date_debut");
	                Timestamp tsFin = rs.getTimestamp("date_fin");

	                LocalDateTime dateDebut = (tsDebut != null) ? tsDebut.toLocalDateTime() : null;
	                LocalDateTime dateFin = (tsFin != null) ? tsFin.toLocalDateTime() : null;

	                double prixTotal = rs.getDouble("prix_total_eur");
	                long idClient = rs.getLong("id_client");
	                long idVehicule = rs.getLong("id_vehicule");
	                String statut = rs.getString("statut");

	                loc location_tempo = new loc(
	                        idLocation,
	                        dateDebut,
	                        dateFin,
	                        prixTotal,
	                        idClient,
	                        idVehicule,
	                        statut
	                );

	                locationListe.add(location_tempo);
	                System.out.println(location_tempo);
	            }

	        } catch (ClassNotFoundException e) {
	            e.printStackTrace();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        } finally {
	            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
	            try { if (st != null) st.close(); } catch (SQLException ignored) {}
	            try { if (cn != null) cn.close(); } catch (SQLException ignored) {}
	        }

	        System.out.println("/******************verification **************************************/");
	        for (loc uneLocation : locationListe) {
	            System.out.println(uneLocation);
	        }
	    }
	}


