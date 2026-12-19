/* ============================================================================
 *  Qn.5 (c) — UNIT 2 of 3 — CheckPromoFixed.java
 *  The REFACTORED, BUG-FREE method.
 *  Runs alone:  javac CheckPromoFixed.java && java CheckPromoFixed
 * ----------------------------------------------------------------------------
 *  BUG 1 (logic)  : ladder ordered widest-band-first, so `score >= 80` was
 *                   unreachable dead code -> highest band must be tested first.
 *  BUG 2 (logic)  : `tier == "GOLD"` compared REFERENCES, not characters
 *                   -> use "GOLD".equals(tier), which is also null-safe.
 *  BUG 3 (syntax) : `balance = 5000` ASSIGNED instead of comparing, and a
 *                   double is not a boolean -> compile error. Use `>=`, the
 *                   threshold the business rule actually means.
 * ==========================================================================*/

public class CheckPromoFixed {

    /* The VIP floor as a named constant rather than a magic number. */
    static final double VIP_BALANCE_THRESHOLD = 5000.0;

    public static void checkPromo(int score, String tier, double balance) {

        /* ---- FIX 1: narrowest / highest band first ---- */
        if (score >= 80) {
            System.out.println("Distinction");
        } else if (score >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");          // added catch-all
        }

        /* ---- FIX 2 + FIX 3: value comparison, and >= not = ---- */
        if ("GOLD".equals(tier) && balance >= VIP_BALANCE_THRESHOLD) {
            System.out.println("VIP Discount Unlocked");
        }
    }

    /* ---------------- proof harness ---------------- */
    public static void main(String[] args) {

        System.out.println("--- 92, GOLD, 7000.0  (was printing 'Pass') ---");
        checkPromo(92, "GOLD", 7000.0);

        System.out.println();
        System.out.println("--- 85, GOLD, 5000.0  (exactly on the threshold) ---");
        checkPromo(85, "GOLD", 5000.0);

        System.out.println();
        System.out.println("--- 64, GOLD, 9000.0 ---");
        checkPromo(64, "GOLD", 9000.0);

        System.out.println();
        System.out.println("--- 90, SILVER, 9000.0 ---");
        checkPromo(90, "SILVER", 9000.0);

        System.out.println();
        System.out.println("--- 40, null, 9000.0  (null tier is safe) ---");
        checkPromo(40, null, 9000.0);

        /* The tier string below is built at run time, so it is a DIFFERENT
           object from the literal "GOLD" and is NOT in the string pool. With
           the original `tier == "GOLD"` this case failed silently; with
           .equals it is handled correctly. This is the single most convincing
           demonstration of BUG 2. */
        System.out.println();
        String runtimeTier = new String("GOLD");
        System.out.println("--- 88, new String(\"GOLD\"), 6000.0 ---");
        System.out.println("    runtimeTier == \"GOLD\"      -> "
                         + (runtimeTier == "GOLD"));
        System.out.println("    \"GOLD\".equals(runtimeTier) -> "
                         + "GOLD".equals(runtimeTier));
        checkPromo(88, runtimeTier, 6000.0);
    }
}
