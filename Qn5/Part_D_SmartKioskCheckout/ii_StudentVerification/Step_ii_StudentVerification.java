/* ============================================================================
 *  Qn.5 (d) (ii)  —  STRICTLY SEPARATE FILE  —  Step_ii_StudentVerification.java
 * ----------------------------------------------------------------------------
 *  REQUIREMENT (ii):
 *      "Prompts for student verification status (boolean) and
 *       wallet balance (double)."
 *
 *  This file solves requirement (ii) ONLY. It compiles and runs on its own:
 *      javac Step_ii_StudentVerification.java
 *      java  Step_ii_StudentVerification
 * ==========================================================================*/

import java.util.Scanner;

public class Step_ii_StudentVerification {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        /* ---------- boolean capture ----------
           Scanner.nextBoolean() accepts the literals true / false in any
           letter case ("TRUE", "True", "true" are all valid) and nothing
           else, so the kiosk cannot be fed a numeric or textual junk value
           for a verification flag. */
        System.out.print("Are you a VERIFIED student? (true/false): ");
        boolean isVerifiedStudent = input.nextBoolean();

        /* ---------- double capture ----------
           The wallet balance is a monetary amount that may carry cents, so it
           is read as a double exactly as the specification demands. */
        System.out.print("Enter your wallet balance (UGX): ");
        double walletBalance = input.nextDouble();

        System.out.println();
        System.out.println("--------- CAPTURED CREDENTIALS ---------");
        System.out.println("Verified student : " + isVerifiedStudent);
        System.out.printf ("Wallet balance   : UGX %.2f%n", walletBalance);

        /* A short note on why the balance is only ever *compared* and
           *subtracted* once in the full program: repeatedly accumulating
           binary floating-point values (0.1 + 0.2 == 0.30000000000000004)
           is what corrupts tariff arithmetic. Part (d) (iii) therefore
           performs the percentage step on exact integer shillings and
           rounds once. */
        System.out.println("Precision guard  : discount computed on whole "
                         + "shillings, rounded once (see step iii).");

        input.close();
    }
}
