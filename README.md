# Projet Java – Connexion MySQL (khalys_location)

## Objectif
Connexion Java à MySQL avec JDBC, récupération des données de la table `location`,
création d’objets Java (`loc`) et stockage dans une ArrayList.

## Base utilisée
- Base : `khalys_location`
- Table : `location`

## Connexion JDBC
```java
String url = "jdbc:mysql://localhost:3306/khalys_location?useSSL=false&serverTimezone=UTC";
String login = "root";
String passwd = "";

Class.forName("com.mysql.cj.jdbc.Driver");
Connection cn = DriverManager.getConnection(url, login, passwd);
