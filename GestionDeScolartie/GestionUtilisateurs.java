package GestionDeScolartie;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestionUtilisateurs {
    private List<Utilisateur> utilisateurs;

    // constructeur sans paramètres
    public GestionUtilisateurs() {
        utilisateurs = new ArrayList<>();
    }

    // ajouter un utilisateur
    public void ajouterUtilisateur(Utilisateur utilisateur) {
        if (utilisateur != null) utilisateurs.add(utilisateur);
    }

    // trier par nom (utilise compareTo de Utilisateur)
    public void trierUtilisateurs() {
        Collections.sort(utilisateurs);
    }

    public void afficherUtilisateurs() {
        for (Utilisateur u : utilisateurs) {
            System.out.println(u);
        }
    }

    public void sauvegarderDansFichier(String nomFichier) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(nomFichier))) {
            out.writeObject(utilisateurs);
            System.out.println("Sauvegarde réussie dans " + nomFichier);
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde: " + e.getMessage());
        }
    }

    public void chargerDepuisFichier(String nomFichier) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(nomFichier))) {
            Utilisateur obj = (Utilisateur) in.readObject();
            if (obj instanceof List) {
                System.out.println("Chargement réussi depuis " + nomFichier);
            }
        } catch (FileNotFoundException fnf) {
            System.err.println("Fichier non trouvé: " + nomFichier);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur chargement: " + e.getMessage());
        }
    }
}
