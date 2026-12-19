/* ============================================================================
 *  Qn.5 (a) — UNIT 1 of 6 — Demo_1_SimpleIf.java
 *  CONSTRUCT: the simple `if`
 *  Runs alone:  javac Demo_1_SimpleIf.java && java Demo_1_SimpleIf
 * ----------------------------------------------------------------------------
 *  OPERATION      : evaluates ONE boolean condition; executes the block when it
 *                   is true and does nothing at all when it is false.
 *  SELECTION RULE : use it for a single optional action with no alternative —
 *                   a guard, a flag, a warning.
 *  KIOSK USE      : flag a wallet that has fallen below the reserve floor.
 * ==========================================================================*/

public class Demo_1_SimpleIf {

    public static void main(String[] args) {

        double walletBalance = 800.0;

        System.out.println("Wallet balance: UGX " + walletBalance);

        if (walletBalance < 1000.0) {                 // one test, no else
            System.out.println("LOW BALANCE: please top up before checkout.");
        }

        System.out.println("Kiosk ready.");           // always runs
    }
}
