/* ============================================================================
 *  Qn.5 (b) — UNIT 1 of 2 — OperatorTrace.java
 *  The EXACT code block from the question, executed verbatim.
 *  Runs alone:  javac OperatorTrace.java && java OperatorTrace
 * ==========================================================================*/

public class OperatorTrace {

    public static void main(String[] args) {

        /* ---------- the question's code block, unaltered ---------- */
        int a = 12, b = 5, c = 2;
        int res1 = a / b + a % b * c;
        int res2 = ++a - b-- + (c *= 3);
        String status = (res1 > 10 && b == 4) ? "APPROVED" : "HOLD";
        System.out.println(a + " | " + b + " | " + c + " | " + res1 + " | "
                         + res2 + " | " + status);
        /* ---------------- end of the question's block -------------- */

        System.out.println();
        System.out.println("---------- FINAL VALUES ----------");
        System.out.println("a      = " + a);
        System.out.println("b      = " + b);
        System.out.println("c      = " + c);
        System.out.println("res1   = " + res1);
        System.out.println("res2   = " + res2);
        System.out.println("status = " + status);
    }
}
