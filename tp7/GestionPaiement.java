package tp7;

public class GestionPaiement {
  public static double lireMontant(String valeur) {
 try {
   double montant = Double.parseDouble(valeur);
if (montant < 0) {
    throw new IllegalArgumentException("Montant négatif");
            }
            return montant;
        } catch (NumberFormatException e) {
            System.out.println(" valeur non numérique");
            return 0;

        } catch (IllegalArgumentException e) {
            System.out.println(" montant négatif");
            return 0;
        }
    }
    public static void main(String[] args) {

        System.out.println(lireMontant("150")); 
        System.out.println(lireMontant("-20"));   
        System.out.println(lireMontant("cvsvz"));   
    }
}

