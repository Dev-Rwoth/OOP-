/* ============================================================================
 *  Qn.5 (d)  —  SmartKioskCheckout.java            (10 marks)
 * ----------------------------------------------------------------------------
 *  The complete, compilable program required by the question. It integrates
 *  the four sub-requirements that are also supplied as strictly separate,
 *  independently runnable files:
 *
 *      (i)   Step_i_PackageMenu.java          -> menu + switch-case selector
 *      (ii)  Step_ii_StudentVerification.java -> boolean + double capture
 *      (iii) Step_iii_NestedIfDiscount.java   -> nested if, 12% discount
 *      (iv)  Step_iv_WalletDeduction.java     -> if...else debit / warning
 *
 *  Compile and run:
 *      javac SmartKioskCheckout.java
 *      java  SmartKioskCheckout
 * ==========================================================================*/

import java.util.Scanner;

public class SmartKioskCheckout {

    /* ---- Tariffs: whole shillings, so no fractional residue exists ------- */
    static final int PRICE_DATA_BUNDLE = 5000;
    static final int PRICE_VOICE_COMBO = 10000;
    static final int PRICE_FIBER_TOPUP = 25000;

    /* ---- Loyalty rule --------------------------------------------------- */
    static final int DISCOUNT_THRESHOLD = 10000;   // UGX
    static final int DISCOUNT_PERCENT   = 12;      // %

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        /* ================================================================
         *  (i)  MENU + switch-case PACKAGE SELECTION
         * ============================================================== */
        System.out.println("=============================================");
        System.out.println("      SMART KIOSK CHECKOUT  |  UGX TARIFFS");
        System.out.println("=============================================");
        System.out.println("   1. Data Bundle .......... UGX  5,000");
        System.out.println("   2. Voice Combo .......... UGX 10,000");
        System.out.println("   3. Fiber Top-Up ......... UGX 25,000");
        System.out.println("---------------------------------------------");
        System.out.print  ("Select a package (1-3): ");

        int choice = input.nextInt();

        String packageName;
        int    packagePrice;

        switch (choice) {

            case 1:
                packageName  = "Data Bundle";
                packagePrice = PRICE_DATA_BUNDLE;
                break;                       // stops fall-through to case 2

            case 2:
                packageName  = "Voice Combo";
                packagePrice = PRICE_VOICE_COMBO;
                break;

            case 3:
                packageName  = "Fiber Top-Up";
                packagePrice = PRICE_FIBER_TOPUP;
                break;

            default:                         // mandatory catch-all
                System.out.println();
                System.out.println("!! INVALID CHOICE: " + choice);
                System.out.println("!! Exiting kiosk session.");
                input.close();
                return;
        }

        System.out.println("Selected: " + packageName
                         + "  (UGX " + packagePrice + ")");
        System.out.println();

        /* ================================================================
         *  (ii)  STUDENT VERIFICATION STATUS + WALLET BALANCE
         * ============================================================== */
        System.out.print("Are you a VERIFIED student? (true/false): ");
        boolean isVerifiedStudent = input.nextBoolean();

        System.out.print("Enter your wallet balance (UGX): ");
        double walletBalance = input.nextDouble();

        /* ================================================================
         *  (iii)  NESTED IF  ->  12% DISCOUNT, PRICE >= UGX 10,000 ONLY
         * ============================================================== */
        double discount = 0.0;
        double payable  = packagePrice;

        if (isVerifiedStudent) {                                // outer

            if (packagePrice >= DISCOUNT_THRESHOLD) {           // inner

                /* Precision guard: the percentage is taken on exact integer
                   shillings and rounded exactly once, so no accumulated
                   binary-floating-point error can reach the amount charged. */
                discount = Math.round(packagePrice * (long) DISCOUNT_PERCENT
                                      / 100.0);
                payable  = packagePrice - discount;

                System.out.println();
                System.out.println(">> Verified student on a qualifying "
                                 + "package: 12% loyalty discount applied.");
            } else {
                System.out.println();
                System.out.println(">> Verified student, but package is below "
                                 + "UGX " + DISCOUNT_THRESHOLD
                                 + ": no discount.");
            }

        } else {
            System.out.println();
            System.out.println(">> Unverified user: no student discount.");
        }

        /* ---------------------- Checkout summary ---------------------- */
        System.out.println();
        System.out.println("------------- CHECKOUT SUMMARY -------------");
        System.out.println("Package          : " + packageName);
        System.out.printf ("Listed price     : UGX %.2f%n", (double) packagePrice);
        System.out.printf ("Student discount : UGX %.2f%n", discount);
        System.out.printf ("Amount payable   : UGX %.2f%n", payable);
        System.out.printf ("Wallet balance   : UGX %.2f%n", walletBalance);
        System.out.println("--------------------------------------------");

        /* ================================================================
         *  (iv)  if...else  ->  DEDUCT  OR  INSUFFICIENT-FUNDS WARNING
         * ============================================================== */
        if (walletBalance >= payable) {

            walletBalance = walletBalance - payable;

            System.out.println("*** PAYMENT SUCCESSFUL ***");
            System.out.printf ("Debited          : UGX %.2f%n", payable);
            System.out.printf ("New balance      : UGX %.2f%n", walletBalance);
            System.out.println(packageName + " has been activated. Thank you.");

        } else {

            System.out.println("!!! INSUFFICIENT FUNDS !!!");
            System.out.printf ("Shortfall        : UGX %.2f%n",
                               payable - walletBalance);
            System.out.println("No amount was deducted. Please top up and "
                             + "retry.");
        }

        input.close();
    }
}
