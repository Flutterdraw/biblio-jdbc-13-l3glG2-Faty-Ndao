package sn.isi.biblio.config;

import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class DatabaseConnection {
    //pour la connexion à la db
    private Connection cnx;
    //pour la préparation des requêtes
    private PreparedStatement pstm;
    //pour le résultat des requêtes de type select
    private ResultSet rs;
    //pour le résultat des requêtes de type insert into, updates, delete etc.
    private int ok;

    private void connect() {
        try {
            Properties pro = new Properties();
            pro.load(
                    getClass().getClassLoader().getResourceAsStream("db.properties")
            );
            Class.forName("org.postgresql.Driver");
            cnx = DriverManager.getConnection(
                    pro.getProperty("db.url"),
                    pro.getProperty("db.user"),
                    pro.getProperty("db.password")
            );
            IO.println("Connect to database successfully");
        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void initPrepar(String sql) {
        connect();
        try {
            pstm = cnx.prepareStatement(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PreparedStatement getPstm() {
        return  pstm;
    }

    public int ExecuteUpdate() {
        connect();
        try {
            return pstm.executeQuery();
        }  catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
