/* ============================================================================
 *  Qn.5 (b) — UNIT 2 of 2 — StepByStepTrace.java
 *  The SAME arithmetic, decomposed one operator at a time so every
 *  intermediate value in the hand-trace can be checked against the machine.
 *  Runs alone:  javac StepByStepTrace.java && java StepByStepTrace
 * ==========================================================================*/

public class StepByStepTrace {

    public static void main(String[] args) {

        int a = 12, b = 5, c = 2;
        System.out.println("START            : a=" + a + "  b=" + b + "  c=" + c);

        /* ---------------- LINE 2:  res1 = a / b + a % b * c ---------------
           Precedence: / % * all bind tighter than +, and all are
           left-associative. NOTHING in this line modifies a, b or c. */
        int intDivision = a / b;                 // 12 / 5 -> 2 (integer, truncated)
        int remainder   = a % b;                 // 12 % 5 -> 2
        int product     = remainder * c;         // 2 * 2  -> 4
        int res1        = intDivision + product; // 2 + 4  -> 6

        System.out.println();
        System.out.println("LINE 2  res1 = a / b + a % b * c");
        System.out.println("  a / b            = " + intDivision
                         + "   <- integer division truncates 2.4 to 2");
        System.out.println("  a % b            = " + remainder);
        System.out.println("  (a % b) * c      = " + product);
        System.out.println("  res1             = " + res1);
        System.out.println("  a,b,c unchanged  : a=" + a + "  b=" + b + "  c=" + c);

        /* ---------------- LINE 3:  res2 = ++a - b-- + (c *= 3) ------------
           Evaluated left to right; each operand's side effect lands before the
           next operand is read. */
        int preIncA = ++a;        // a becomes 13, EXPRESSION yields 13
        System.out.println();
        System.out.println("LINE 3  res2 = ++a - b-- + (c *= 3)");
        System.out.println("  ++a   : pre-increment  -> a is now " + a
                         + ", expression value = " + preIncA);

        int postDecB = b--;       // EXPRESSION yields 5, then b becomes 4
        System.out.println("  b--   : post-decrement -> expression value = "
                         + postDecB + ", b is now " + b);

        c *= 3;                   // c becomes 6, compound assignment yields 6
        int compoundC = c;
        System.out.println("  c *= 3: compound assign -> c is now " + c
                         + ", expression value = " + compoundC);

        int res2 = preIncA - postDecB + compoundC;   // 13 - 5 + 6
        System.out.println("  res2  = " + preIncA + " - " + postDecB + " + "
                         + compoundC + " = " + res2);

        /* ---------------- LINE 4: the ternary ---------------- */
        boolean left  = res1 > 10;      // 6 > 10  -> false
        boolean right = b == 4;         // 4 == 4  -> true (but short-circuited)
        String status = (res1 > 10 && b == 4) ? "APPROVED" : "HOLD";

        System.out.println();
        System.out.println("LINE 4  status = (res1 > 10 && b == 4) ? ...");
        System.out.println("  res1 > 10        = " + left + "   (6 > 10)");
        System.out.println("  b == 4           = " + right
                         + "   <- TRUE, but && short-circuits and never "
                         + "evaluates it");
        System.out.println("  whole condition  = false  ->  status = " + status);

        System.out.println();
        System.out.println("---------- FINAL VALUES ----------");
        System.out.println(a + " | " + b + " | " + c + " | " + res1 + " | "
                         + res2 + " | " + status);
    }
}
