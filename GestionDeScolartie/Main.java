package GestionDeScolartie;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

        // Create a simple user
        Utilisateur u = new Utilisateur(
                "Adam Nouiri",
                "adam@bts-kendi.ma",
                new Date()
        );

        // Create an employee
        Employe e = new Employe(
                new Date(),
                1111,
                "Sara Benali",
                "sara@bts-kendi.ma",
                new Date()
        );

        // Create a teacher
        Enseignant ens = new Enseignant(
                "Math",
                12,
                new Date(),
                2222,
                "Hassan Idrissi",
                "hassan@bts-kendi.ma",
                new Date()
        );

        // Put them inside the manager
        GestionUtilisateurs gestion = new GestionUtilisateurs();
        gestion.ajouterUtilisateur(u);
        gestion.ajouterUtilisateur(e);
        gestion.ajouterUtilisateur(ens);

        // Display
        System.out.println("\n--- Liste des utilisateurs ---");
        gestion.afficherUtilisateurs();

        // Sort and display again
        System.out.println("\n--- Liste triée ---");
        gestion.trierUtilisateurs();
        gestion.afficherUtilisateurs();
    }
}

    