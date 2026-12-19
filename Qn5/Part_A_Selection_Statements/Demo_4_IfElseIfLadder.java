/* ============================================================================
 *  Qn.5 (a) — UNIT 4 of 6 — Demo_4_IfElseIfLadder.java
 *  CONSTRUCT: the `if...else if` ladder
 *  Runs alone:  javac Demo_4_IfElseIfLadder.java && java Demo_4_IfElseIfLadder
 * ----------------------------------------------------------------------------
 *  OPERATION      : a chain of conditions tested TOP-DOWN. The first condition
 *                   that is true wins; every remaining rung is skipped. The
 *                   trailing `else` is the catch-all.
 *  SELECTION RULE : use it for RANGES and for unrelated boolean expressions —
 *                   anything a `switch` cannot test, such as `>=`, `<`,
 *                   compound conditions or method calls.
 *  CRITICAL        : ORDER IS THE LOGIC. Put the narrowest / highest band
 *                   first; a wide band placed first swallows every band below
 *                   it (the exact defect fixed in Qn.5 (c)).
 *  KIOSK USE      : map a loyalty score to a discount tier.
 * ==========================================================================*/

public class Demo_4_IfElseIfLadder {

    public static void main(String[] args) {

        int[] scores = { 92, 71, 55, 20 };

        for (int score : scores) {

            String tier;

            if (score >= 80) {            // narrowest band FIRST
                tier = "PLATINUM  (15% off)";
            } else if (score >= 65) {
                tier = "GOLD      (10% off)";
            } else if (score >= 50) {
                tier = "SILVER     (5% off)";
            } else {                      // catch-all
                tier = "STANDARD   (0% off)";
            }

            System.out.println("Loyalty score " + score + "  ->  " + tier);
        }
    }
}
