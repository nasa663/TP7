package Partie3;

public class Limontant {

    public double lireMontantAvecPropagation(String valeur)
            throws NumberFormatException, IllegalArgumentException {
        double montant = Double.parseDouble(valeur);
        if (montant < 0) {
            throw new IllegalArgumentException(
                "Le montant ne peut pas être négatif : " + montant);
        }
        return montant;
    }

    public static void main(String[] args) {
        Limontant obj = new Limontant();
        String[] testValues = {"120.0", "abc", "-30.0"};

        for (String val : testValues) {
            try {
                double montant = obj.lireMontantAvecPropagation(val);
                System.out.println("Montant lu avec succès : " + montant);
            } catch (NumberFormatException e) {
                System.out.println("Format invalide pour \"" + val + "\" : " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Valeur négative pour \"" + val + "\" : " + e.getMessage());
            }
        }
    }
}