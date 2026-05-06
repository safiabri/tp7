package tp7;

public class GestionTransactions {

	    public static double lireTransaction(double[] tab, int index) {
	        return tab[index];
	    }

	    public static void main(String[] args) {

	        double[] transactions = {100.0, 200.0, 300.0};

	        try {
	            System.out.println("Transaction : " + lireTransaction(transactions, 5));

	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Erreur : indice invalide du tableau");

	        } catch (NullPointerException e) {
	            System.out.println("Erreur : tableau non initialisé");
	        }

	        try {
	            double[] tabNull = null;
	            System.out.println("Transaction : " + lireTransaction(tabNull, 0));

	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Erreur : indice invalide du tableau");

	        } catch (NullPointerException e) {
	            System.out.println("Erreur : tableau non initialisé");
	        }
	    }
	}

