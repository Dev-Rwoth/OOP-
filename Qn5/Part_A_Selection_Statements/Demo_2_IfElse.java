/* ============================================================================
 *  Qn.5 (a) — UNIT 2 of 6 — Demo_2_IfElse.java
 *  CONSTRUCT: `if...else`
 *  Runs alone:  javac Demo_2_IfElse.java && java Demo_2_IfElse
 * ----------------------------------------------------------------------------
 *  OPERATION      : one condition, TWO mutually exclusive paths; exactly one
 *                   of the two blocks always executes.
 *  SELECTION RULE : use it for a genuine binary decision — pass/fail,
 *                   afford/cannot afford, permit/deny.
 *  KIOSK USE      : debit the wallet or refuse the transaction.
 * ==========================================================================*/

public class Demo_2_IfElse {

    public static void main(String[] args) {

        double walletBalance = 4000.0;
        double payable       = 5000.0;

        if (walletBalance >= payable) {
            walletBalance -= payable;
            System.out.printf("PAID. New balance: UGX %.2f%n", walletBalance);
        } else {
            System.out.printf("DECLINED. Shortfall: UGX %.2f%n",
                              payable - walletBalance);
        }
    }
}
