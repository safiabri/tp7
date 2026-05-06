package tp7;

public class GestionPiement {
	    public static double lireMontant(String valeur)
	            throws NumberFormatException, IllegalArgumentException {

	        double montant = Double.parseDouble(valeur);

	        if (montant < 0) {
	            throw new IllegalArgumentException("montant negatif");
	        }

	        return montant;
	    }

	    public static void main(String[] args) {

	        try {
	            System.out.println("montant 1 : " + lireMontant("150"));
	            System.out.println("montant 2 : " + lireMontant("-20"));
	            System.out.println("montant 3 : " + lireMontant("abc"));

	        } catch (NumberFormatException e) {
	            System.out.println("Erreur technique : valeur non numérique");

	        } catch (IllegalArgumentException e) {
	            System.out.println("Erreur métier : montant négatif");
	        }

	        System.out.println("Fin du programme");
	    }
	}

