/* ============================================================================
 * Qn.3 (c) - THE CORRECTED, COMPILABLE VERSION
 * ----------------------------------------------------------------------------
 * All three defects repaired:
 *
 *   DEFECT 1  File name did not match the public class name.
 *             "tellerapp.java" holding "public class TellerApp"
 *             FIX: the file is now named TellerApp.java (exact case).
 *
 *   DEFECT 2  Reassignment of a final variable.
 *             "final double VAT_RATE = 0.18;" then "VAT_RATE = 0.20;"
 *             FIX: declare the constant ONCE with its intended value.
 *
 *   DEFECT 3  main() was not declared static.
 *             "public void main(String[] args)"
 *             FIX: "public static void main(String[] args)".
 *
 * NOTE ON DEFECT 3: on JDK 21 and earlier this is a hard RUNTIME failure
 * ("Main method is not static in class TellerApp"). From JDK 25 onward,
 * JEP 512 permits an instance main method, so the original would launch.
 * It remains a defect for this cross-platform teller terminal, because
 * branch machines running older JREs would refuse to start it.
 * ========================================================================== */

public class TellerApp {                                  // FIX 1: file = TellerApp.java

    /* The VAT rate is a policy constant: declared final and assigned exactly
       once, which is the whole purpose of 'final'. Naming it in UPPER_SNAKE
       follows the Java constant convention. */
    private static final double VAT_RATE = 0.18;          // FIX 2: assigned once only

    public static void main(String[] args) {              // FIX 3: static

        System.out.println("\n===== KAMPALA FINTECH TELLER TERMINAL =====\n");

        System.out.println("Configured VAT: " + VAT_RATE);
        System.out.printf ("Configured VAT: %.0f%%%n", VAT_RATE * 100);

        /* Demonstrating that the corrected constant actually works. */
        double unitPrice = 12_500.50;
        int    qty       = 4;
        double subtotal  = qty * unitPrice;
        double vat       = subtotal * VAT_RATE;
        double total     = subtotal + vat;

        System.out.println();
        System.out.printf("Subtotal      : UGX %,10.2f%n", subtotal);
        System.out.printf("VAT @ %.0f%%     : UGX %,10.2f%n", VAT_RATE * 100, vat);
        System.out.printf("Grand Total   : UGX %,10.2f%n", total);
        System.out.println();
    }
}
