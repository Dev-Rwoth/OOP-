/* ============================================================================
 *  Qn.5 (a) — UNIT 3 of 6 — Demo_3_NestedIf.java
 *  CONSTRUCT: the nested `if`
 *  Runs alone:  javac Demo_3_NestedIf.java && java Demo_3_NestedIf
 * ----------------------------------------------------------------------------
 *  OPERATION      : an `if` placed INSIDE another `if`. The inner test is only
 *                   reached when the outer test has already passed, so the
 *                   conditions are evaluated in a deliberate hierarchy.
 *  SELECTION RULE : use it when conditions are DEPENDENT and each failure level
 *                   needs its own treatment or message. A flat `&&` collapses
 *                   all failures into one indistinguishable outcome.
 *  KIOSK USE      : verified student (outer) AND qualifying tariff (inner).
 * ==========================================================================*/

public class Demo_3_NestedIf {

    public static void main(String[] args) {

        boolean isVerifiedStudent = true;
        int     packagePrice      = 5000;

        if (isVerifiedStudent) {                      // level 1: identity
            if (packagePrice >= 10000) {              // level 2: tariff band
                System.out.println("12% loyalty discount applied.");
            } else {
                System.out.println("Verified, but tariff below UGX 10,000 "
                                 + "-> no discount.");
            }
        } else {
            System.out.println("Not a verified student -> no discount.");
        }
    }
}
