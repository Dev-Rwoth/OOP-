/* ============================================================================
 *  Qn.5 (c) — UNIT 3 of 3 — BugProof_ReferenceVsEquals.java
 *  Isolated proof of BUG 1 (dead ladder rung) and BUG 2 (== on String).
 *  Runs alone:  javac BugProof_ReferenceVsEquals.java
 *               && java BugProof_ReferenceVsEquals
 * ----------------------------------------------------------------------------
 *  BUG 3 cannot be demonstrated at run time because it does not compile at
 *  all: see CheckPromoBroken.java.BROKEN and the captured javac output in
 *  Part_C_Answer.md.
 * ==========================================================================*/

public class BugProof_ReferenceVsEquals {

    /* The ORIGINAL, wrongly ordered ladder (BUG 1), with the uncompilable
       balance test removed so that the dead rung can be observed. */
    static void brokenLadder(int score) {
        if (score >= 50) {
            System.out.println("    output: Pass");
        } else if (score >= 80) {
            System.out.println("    output: Distinction");   // UNREACHABLE
        }
    }

    static void fixedLadder(int score) {
        if (score >= 80) {
            System.out.println("    output: Distinction");
        } else if (score >= 50) {
            System.out.println("    output: Pass");
        } else {
            System.out.println("    output: Fail");
        }
    }

    public static void main(String[] args) {

        System.out.println("=== BUG 1: ladder order ===");
        int[] scores = { 95, 80, 79, 50, 49 };

        System.out.println("-- BROKEN order (>= 50 tested first) --");
        for (int s : scores) {
            System.out.println("  score " + s + ":");
            brokenLadder(s);
        }

        System.out.println();
        System.out.println("-- FIXED order (>= 80 tested first) --");
        for (int s : scores) {
            System.out.println("  score " + s + ":");
            fixedLadder(s);
        }
        System.out.println();
        System.out.println("A score of 95 printed 'Pass' instead of "
                         + "'Distinction': the >= 80 rung was DEAD CODE.");

        System.out.println();
        System.out.println("=== BUG 2: == versus .equals on String ===");

        String literalTier = "GOLD";                 // interned in the pool
        String runtimeTier = new String("GOLD");     // a distinct object
        String builtTier   = "GO" + readSuffix();    // built at run time

        System.out.println("literalTier == \"GOLD\"         -> "
                         + (literalTier == "GOLD"));
        System.out.println("runtimeTier == \"GOLD\"         -> "
                         + (runtimeTier == "GOLD")
                         + "   <-- SAME TEXT, WRONG ANSWER");
        System.out.println("builtTier   == \"GOLD\"         -> "
                         + (builtTier == "GOLD")
                         + "   <-- SAME TEXT, WRONG ANSWER");
        System.out.println();
        System.out.println("\"GOLD\".equals(literalTier)     -> "
                         + "GOLD".equals(literalTier));
        System.out.println("\"GOLD\".equals(runtimeTier)     -> "
                         + "GOLD".equals(runtimeTier));
        System.out.println("\"GOLD\".equals(builtTier)       -> "
                         + "GOLD".equals(builtTier));
        System.out.println("\"GOLD\".equals(null)            -> "
                         + "GOLD".equals(null) + "   (null-safe, no exception)");
        System.out.println();
        System.out.println("A tier read from a Scanner, a database or a USSD "
                         + "gateway is built at run time, so == fails for a "
                         + "genuine GOLD customer.");
    }

    /* Forces the concatenation to happen at run time rather than being folded
       into a compile-time constant by the compiler. */
    static String readSuffix() {
        return "LD";
    }
}
