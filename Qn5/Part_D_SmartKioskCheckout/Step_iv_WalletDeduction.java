/* ============================================================================
 *  Qn.5 (d) (iv)  —  STRICTLY SEPARATE FILE  —  Step_iv_WalletDeduction.java
 * ----------------------------------------------------------------------------
 *  REQUIREMENT (iv):
 *      "Uses an if...else block to deduct the payable amount from wallet
 *       balance or print an insufficient funds warning."
 *
 *  This file solves requirement (iv) ONLY. It compiles and runs on its own:
 *      javac Step_iv_WalletDeduction.java
 *      java  Step_iv_WalletDeduction
 * ==========================================================================*/

import java.util.Scanner;

public class Step_iv_WalletDeduction {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Payable amount (UGX): ");
        double payable = input.nextDouble();

        System.out.print("Wallet balance (UGX): ");
        double walletBalance = input.nextDouble();

        System.out.println();

        /* ---------------- THE if...else BLOCK ----------------
           Exactly two mutually exclusive outcomes, so if...else is the right
           construct: either the wallet can fund the purchase or it cannot.
           The balance is compared ONCE and mutated ONCE -- an account must
           never be debited on a branch that also prints a failure. */
        if (walletBalance >= payable) {

            walletBalance = walletBalance - payable;      // the debit

            System.out.println("*** TRANSACTION SUCCESSFUL ***");
            System.out.printf ("Amount debited     : UGX %.2f%n", payable);
            System.out.printf ("Remaining balance  : UGX %.2f%n", walletBalance);

        } else {

            double shortfall = payable - walletBalance;

            System.out.println("!!! INSUFFICIENT FUNDS !!!");
            System.out.printf ("Amount required    : UGX %.2f%n", payable);
            System.out.printf ("Wallet balance     : UGX %.2f%n", walletBalance);
            System.out.printf ("Shortfall          : UGX %.2f%n", shortfall);
            System.out.println("Please top up your wallet and try again.");
            System.out.println("Balance left untouched: no partial debit.");
        }

        input.close();
    }
}
