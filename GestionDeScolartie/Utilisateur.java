package GestionDeScolartie;
import java.io.Serializable;
import java.util.Date;

public class Utilisateur implements Serializable, Comparable<Utilisateur> {
    private int idUser;
    private String nomComplet;
    private String email;
    private Date dateNaissance;
    private static int nbUsers = 0;


    public static int incrIdUser() {
        nbUsers++;
        return nbUsers;
    }

    public static int countUsers() {
        return nbUsers;
    }

    // vérifie l'email: si correct retourne l'email, sinon affiche message et retourne null
    public String verifEmail(String email) {
        if (email != null && email.contains("@bts-kendi.ma")) {
            return email;
        } else {
            System.out.println("Attention email incorrect : email non ajouté");
            return null;
        }
    }

    // constructeur 3 params
    public Utilisateur(String nomComplet, String email, Date dateNaissance) {
        this.idUser = incrIdUser();
        this.nomComplet = nomComplet;
        String valid = verifEmail(email);
        if (valid != null) {
            this.email = valid;
        } else {
            this.email = null;
        }
        this.dateNaissance = dateNaissance;
    }

    @Override
    public String toString() {
        return "Nom: " + nomComplet + " | Email: " + (email == null ? "non fourni" : email);
    }

    // getters & setters
    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    @Override
    public int compareTo(Utilisateur autre) {
        if (autre == null || autre.getNomComplet() == null) return 1;
        if (this.nomComplet == null) return -1;
        return this.nomComplet.compareToIgnoreCase(autre.getNomComplet());
    }
}

