package Partie2;

public class LireMontant {

    public double lireMontant(String valeur) {
        double montant = 0.0;
        try {
            montant = Double.parseDouble(valeur);
            if (montant < 0) {
                throw new IllegalArgumentException(
                    "Le montant ne peut pas être négatif : " + montant);
            }
        } catch (NumberFormatException e) {
            System.out.println("Valeur non numérique : \"" + valeur
                + "\" → valeur par défaut 0.0 utilisée.");
        } catch (IllegalArgumentException e) {
            System.out.println("Montant invalide : " + e.getMessage()
                + " → valeur par défaut 0.0 utilisée.");
            montant = 0.0;
        }
        return montant;
    }

    public static void main(String[] args) {
        LireMontant obj = new LireMontant();

        System.out.println("lireMontant(\"abc\")  → " + obj.lireMontant("abc"));
        System.out.println("lireMontant(\"-5\")   → " + obj.lireMontant("-5"));
        System.out.println("lireMontant(\"75.5\") → " + obj.lireMontant("75.5"));
    }
}