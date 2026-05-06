package tp7;

public class EreursPaiment {
	    private double solde; 
public EreursPaiment(double solde) {
	        this.solde = solde;
	    }
public static double effectuerPaiement(double montant, double solde) {

    if (montant <= 0) {
        throw new IllegalArgumentException("montant invalide");
    }

    if (montant > solde) {
        throw new ArithmeticException("solde insuffisant");
    }

    return solde - montant;
}
public static double montant(String valeur) {

    try {
        double montant = Double.parseDouble(valeur);

        if (montant < 0) {
            throw new IllegalArgumentException("valeur negatif");
        }

        return montant;

    } catch (NumberFormatException e) {
        System.out.println("valeur non numérique");
        return 0;

    } catch (IllegalArgumentException e) {
        System.out.println("Erreur : montant négatif");
        return 0;
    }
    finally {
        System.out.println("Fin de la transaction");
    }
}

   
	}


