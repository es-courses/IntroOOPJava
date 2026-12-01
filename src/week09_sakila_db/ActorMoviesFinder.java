package week09_sakila_db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ActorMoviesFinder {

    public void findActorMovies() {
        Connection conn = SakilaConnection.getConnection();
        if(conn != null) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Actor's last name: ");
            String lname = sc.nextLine();
            System.out.print("Actor's first name: ");
            String fname = sc.nextLine();
            String query = "SELECT f.title as film_title FROM film f " +
                    "INNER JOIN film_actor fa ON f.film_id=fa.film_id " +
                    "INNER JOIN actor a ON a.actor_id=fa.actor_id " +
                    "WHERE a.first_name=? AND a.last_name=?";
            try {
                PreparedStatement ps = conn.prepareStatement(query);
                ps.setString(1, fname);
                ps.setString(2, lname);
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    String title = rs.getString("film_title");
                    System.out.println(title);
                }
            }
            catch(SQLException e){
                System.out.println(e.getMessage());
            }
        }
        else {
            System.out.println("Connection to DB failed.");
        }
    }


    public static void main() {
        ActorMoviesFinder af = new ActorMoviesFinder();
        af.findActorMovies();
    }
}
