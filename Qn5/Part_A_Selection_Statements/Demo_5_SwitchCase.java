/* ============================================================================
 *  Qn.5 (a) — UNIT 5 of 6 — Demo_5_SwitchCase.java
 *  CONSTRUCT: `switch`-case with `break` and `default`
 *  Runs alone:  javac Demo_5_SwitchCase.java && java Demo_5_SwitchCase
 * ----------------------------------------------------------------------------
 *  OPERATION      : ONE expression is evaluated once and its value is matched
 *                   against constant `case` labels via a jump table, rather
 *                   than re-tested rung by rung.
 *  SELECTION RULE : use it when a single variable is compared against many
 *                   DISCRETE, CONSTANT values — USSD menu codes, package ids,
 *                   month numbers. Legal types: byte, short, char, int, their
 *                   wrappers, String and enum. It cannot test ranges.
 *  WHY `break`    : without it control FALLS THROUGH into the next case and
 *                   keeps executing (see UNIT 6 for the damage).
 *  WHY `default`  : it is the only defence against values outside the menu; a
 *                   switch with no default silently does nothing for input 9
 *                   or -1, leaving variables unassigned and the kiosk in an
 *                   undefined state.
 * ==========================================================================*/

public class Demo_5_SwitchCase {

    public static void main(String[] args) {

        int[] menuCodes = { 1, 2, 3, 9 };

        for (int choice : menuCodes) {

            System.out.print("USSD code " + choice + "  ->  ");

            switch (choice) {
                case 1:
                    System.out.println("Data Bundle   UGX  5,000");
                    break;
                case 2:
                    System.out.println("Voice Combo   UGX 10,000");
                    break;
                case 3:
                    System.out.println("Fiber Top-Up  UGX 25,000");
                    break;
                default:
                    System.out.println("INVALID CODE - session terminated");
                    break;
            }
        }
    }
}
