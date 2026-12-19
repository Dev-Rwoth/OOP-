/* ============================================================================
 * Qn.2 (d) - DRIVER: why composition beats deep inheritance.
 * ========================================================================== */

public class PartD_Demo {

    public static void main(String[] args) {

        System.out.println("\n===== THE PROBLEM WITH DEEP INHERITANCE =====\n");
        System.out.println("  A rigid is-a hierarchy forces a class per combination:");
        System.out.println();
        System.out.println("    YouthBeneficiary");
        System.out.println("      +-- MentoredYouth");
        System.out.println("            +-- GrantedMentoredYouth");
        System.out.println("                  +-- GrantedMentoredAgriYouth");
        System.out.println("                  +-- GrantedMentoredSoftwareYouth   ...");
        System.out.println();
        System.out.println("  3 categories x mentored? x granted? = 12 classes,");
        System.out.println("  and the count MULTIPLIES with every new dimension.");
        System.out.println("  This is the combinatorial class explosion.");

        System.out.println("\n===== COMPOSITION: ONE CLASS, ASSEMBLED AT RUN TIME =====\n");

        YouthBeneficiary sarah = new YouthBeneficiary(
                "AG-001", "Nakato Sarah", "Gulu", "AgriTech");

        System.out.println("  Newly registered, nothing attached yet:");
        System.out.println("    mentor : " + sarah.mentorSummary());
        System.out.println("    grant  : " + sarah.grantSummary());

        System.out.println("\n  -- Hub assigns a mentor --");
        Mentor ojok = new Mentor("Ojok Patrick", "Agronomy", 12, "0772000111");
        sarah.assignMentor(ojok);
        System.out.println("    mentor : " + sarah.mentorSummary());

        System.out.println("\n  -- Ministry awards a micro-grant --");
        MicroGrant g1 = new MicroGrant("GR-2026-0481", 1_200_000.0, "0772111222");
        sarah.awardGrant(g1);
        System.out.println("    grant  : " + sarah.grantSummary());

        System.out.println("\n===== DELEGATION AND ENCAPSULATED RULES =====\n");

        System.out.println("  Attempt disbursement BEFORE approval:");
        System.out.println("    receiveFunds(400,000) -> " + sarah.receiveFunds(400_000.0));
        System.out.println("    (refused: MicroGrant enforces its own approval rule)");

        g1.approve();
        System.out.println("\n  After approval:");
        System.out.println("    receiveFunds(400,000) -> " + sarah.receiveFunds(400_000.0));
        System.out.println("    receiveFunds(500,000) -> " + sarah.receiveFunds(500_000.0));
        System.out.println("    receiveFunds(900,000) -> " + sarah.receiveFunds(900_000.0)
                           + "  (refused: exceeds remaining balance)");
        System.out.println("\n    " + sarah.grantSummary());

        System.out.println("\n===== RUN-TIME RECONFIGURATION =====\n");
        System.out.println("  Mentor Ojok is transferred to another district.");
        Mentor achan = new Mentor("Achan Betty", "Agribusiness", 7, "0701444555");
        sarah.assignMentor(achan);
        System.out.println("    new mentor : " + sarah.mentorSummary());
        System.out.println();
        System.out.println("  => The SAME object changed collaborator while running.");
        System.out.println("     With inheritance the mentor would be baked into the");
        System.out.println("     type at compile time; changing it would require");
        System.out.println("     destroying the object and rebuilding it as another");
        System.out.println("     class - an object cannot change its type in Java.");

        System.out.println("\n===== INDEPENDENT EVOLUTION =====\n");
        System.out.println("  A change to the grant ceiling touches MicroGrant only.");
        System.out.println("  No subclass recompiles, no base class breaks.");
        System.out.println("  Contrast: altering a field in a deep base class forces");
        System.out.println("  every descendant to be revalidated - the fragile base");
        System.out.println("  class problem.");

        System.out.println("\n===== FINAL RECORD =====\n");
        System.out.println("  " + sarah);
        System.out.println();
    }
}
