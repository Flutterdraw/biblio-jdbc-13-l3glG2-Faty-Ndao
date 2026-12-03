package config;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
