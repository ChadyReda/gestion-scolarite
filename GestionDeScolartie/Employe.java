package GestionDeScolartie;
import java.util.Date;

public class Employe extends Utilisateur {
    private Date dateRecrutement;
    private int ppr;

    public Employe(Date dateRecrutement, int ppr, String nomComplet, String email, Date dateNaissance) {
        super(nomComplet, email, dateNaissance);
        this.dateRecrutement = dateRecrutement;
        this.ppr = ppr;
    }

    public boolean equals(Employe e) {
        if (e == null) return false;
        return this.getIdUser() == e.getIdUser();
    }

    @Override
    public int getIdUser() {
        return super.getIdUser();
    }

    @Override
    public String toString() {
        return super.toString() + " | PPR: " + ppr + " | DateRecrutement: " + dateRecrutement;
    }
}
