package Loc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class loc_connect_debut {



	    public static void main(String[] args) {

	        System.out.println("********recupération des datas de la base mysql***");
	        System.out.println("connection a mysql khalys_location");

	        String url = "jdbc:mysql://localhost:3306/khalys_location?useSSL=false&serverTimezone=UTC";
	        String login = "root";
	        String passwd = "";

	        Connection cn = null;
	        Statement st = null;
	        ResultSet rs = null;

	        try {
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
	                System.out.println("-----------recup data from mysql------------------------");
	                System.out.println(rs.getLong("id_location"));
	                System.out.println(rs.getTimestamp("date_debut"));
	                System.out.println(rs.getTimestamp("date_fin"));
	                System.out.println(rs.getDouble("prix_total_eur"));
	                System.out.println(rs.getLong("id_client"));
	                System.out.println(rs.getLong("id_vehicule"));
	                System.out.println(rs.getString("statut"));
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
	    }
	}


