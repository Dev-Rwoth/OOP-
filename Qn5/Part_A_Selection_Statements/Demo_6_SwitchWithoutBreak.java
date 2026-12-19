/* ============================================================================
 *  Qn.5 (a) — UNIT 6 of 6 — Demo_6_SwitchWithoutBreak.java
 *  CONSTRUCT: proof of WHY `break` and `default` are critical
 *  Runs alone:  javac Demo_6_SwitchWithoutBreak.java
 *               && java Demo_6_SwitchWithoutBreak
 * ----------------------------------------------------------------------------
 *  This unit runs the SAME menu twice: once with the `break` statements
 *  removed, once correctly. The output is the evidence that fall-through
 *  overcharges a customer, and that a missing `default` leaves an invalid
 *  selection completely unhandled.
 * ==========================================================================*/

public class Demo_6_SwitchWithoutBreak {

    public static void main(String[] args) {

        int choice = 1;                 // customer wants the UGX 5,000 bundle

        /* ---------- BROKEN: no break, no default ---------- */
        System.out.println("--- BROKEN switch (no break, no default) ---");
        int brokenPrice = 0;
        switch (choice) {
            case 1:
                brokenPrice = 5000;     // falls through ...
            case 2:
                brokenPrice = 10000;    // ... overwritten ...
            case 3:
                brokenPrice = 25000;    // ... overwritten again
        }
        System.out.println("Customer chose 1 but is charged: UGX " + brokenPrice);

        /* ---------- CORRECT: break on every case, default present ------- */
        System.out.println();
        System.out.println("--- CORRECT switch (break + default) ---");
        int correctPrice = 0;
        switch (choice) {
            case 1:
                correctPrice = 5000;
                break;
            case 2:
                correctPrice = 10000;
                break;
            case 3:
                correctPrice = 25000;
                break;
            default:
                System.out.println("Invalid selection rejected.");
                break;
        }
        System.out.println("Customer chose 1 and is charged: UGX " + correctPrice);

        /* ---------- missing default, invalid input ---------- */
        System.out.println();
        System.out.println("--- Missing default, invalid input 9 ---");
        int unhandled = 9;
        int price = -1;                 // sentinel: never assigned
        switch (unhandled) {
            case 1: price = 5000;  break;
            case 2: price = 10000; break;
            case 3: price = 25000; break;
        }
        System.out.println("Price after switch: " + price
                         + "  (silently unhandled - no branch ran)");
    }
}
