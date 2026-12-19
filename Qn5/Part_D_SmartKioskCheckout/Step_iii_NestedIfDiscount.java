/* ============================================================================
 *  Qn.5 (d) (iii)  —  STRICTLY SEPARATE FILE  —  Step_iii_NestedIfDiscount.java
 * ----------------------------------------------------------------------------
 *  REQUIREMENT (iii):
 *      "Uses a nested if to apply a 12% discount only if the user is a
 *       verified student AND the package price is >= UGX 10,000."
 *
 *  This file solves requirement (iii) ONLY. It compiles and runs on its own:
 *      javac Step_iii_NestedIfDiscount.java
 *      java  Step_iii_NestedIfDiscount
 * ==========================================================================*/

import java.util.Scanner;

public class Step_iii_NestedIfDiscount {

    static final double DISCOUNT_RATE      = 0.12;   // 12 %
    static final int    DISCOUNT_THRESHOLD = 10000;  // UGX

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Package price (UGX): ");
        int packagePrice = input.nextInt();

        System.out.print("Verified student? (true/false): ");
        boolean isVerifiedStudent = input.nextBoolean();

        double discount = 0.0;
        double payable  = packagePrice;

        /* ---------------- THE NESTED IF ----------------
           A genuine nested if, not a single && condition: the OUTER if tests
           identity (is this a verified student at all?) and only then does
           the INNER if test the tariff band. The two tests are deliberately
           kept on separate levels because they fail for different business
           reasons and therefore deserve different messages. */
        if (isVerifiedStudent) {                              // outer test

            if (packagePrice >= DISCOUNT_THRESHOLD) {         // inner test

                /* Precision guard: 12 % of an exact whole-shilling price is
                   computed in integer arithmetic (price * 12 / 100) rather
                   than as price * 0.12, so no binary-fraction residue can
                   enter the amount. Math.round then fixes a single, clean
                   shilling value. */
                long exactDiscount = Math.round(packagePrice * 12L / 100.0);
                discount = exactDiscount;
                payable  = packagePrice - discount;

                System.out.println("[OK] Verified student + qualifying "
                                 + "package -> 12% loyalty discount applied.");
            } else {
                System.out.println("[--] Verified student, but package is "
                                 + "below UGX " + DISCOUNT_THRESHOLD
                                 + " -> no discount.");
            }

        } else {
            System.out.println("[--] Not a verified student -> no discount.");
        }

        System.out.println();
        System.out.printf("Listed price : UGX %.2f%n", (double) packagePrice);
        System.out.printf("Discount     : UGX %.2f%n", discount);
        System.out.printf("Payable      : UGX %.2f%n", payable);

        input.close();
    }
}
