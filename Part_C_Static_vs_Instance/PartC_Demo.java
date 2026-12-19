/* ============================================================================
 * Qn.1 (c) - DRIVER for the CORRECTED class.
 * Proves the static method runs BEFORE any object exists, and that the
 * national counter is now accurate.
 * ========================================================================== */

public class PartC_Demo {

    public static void main(String[] args) {

        System.out.println("\n##### STEP 1: static call with ZERO objects in existence #####\n");

        /* This is the exact call that FAILED TO COMPILE in the junior
           developer's version. It now works, because the method is static. */
        CorrectedYouthParticipant.printProgramSummary();

        System.out.println("\n##### STEP 2: register youths across districts #####\n");

        CorrectedYouthParticipant p1 = new CorrectedYouthParticipant(
                "CM900121ABCD", "Nakato Sarah", "Gulu",    500_000.0);
        CorrectedYouthParticipant p2 = new CorrectedYouthParticipant(
                "CF880456EFGH", "Okello Brian", "Mbarara", 750_000.0);
        CorrectedYouthParticipant p3 = new CorrectedYouthParticipant(
                "CM010789IJKL", "Atim Grace",   "Lira",    600_000.0);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println("\n##### STEP 3: the national counter is now CORRECT #####\n");
        CorrectedYouthParticipant.printProgramSummary();

        System.out.println("\n  Every access route returns the SAME shared value:");
        System.out.println("    via class name : " + CorrectedYouthParticipant.getTotalRegisteredYouths());
        System.out.println("    via p1         : " + p1.getTotalRegisteredYouths());
        System.out.println("    via p2         : " + p2.getTotalRegisteredYouths());
        System.out.println("    via p3         : " + p3.getTotalRegisteredYouths());
        System.out.println("\n  (Broken version printed 1, 1, 1. Correct version prints 3, 3, 3.)");

        System.out.println("\n##### STEP 4: instance state stays independent #####\n");
        p1.receiveGrant(300_000.0);
        System.out.printf("  After crediting Nakato 300,000:%n");
        System.out.printf("    Nakato : UGX %,.2f  (changed)%n",   p1.getGrantBalance());
        System.out.printf("    Okello : UGX %,.2f  (unchanged)%n", p2.getGrantBalance());
        System.out.printf("    Atim   : UGX %,.2f  (unchanged)%n", p3.getGrantBalance());

        System.out.println("\n  ...while the SHARED class total absorbed the change:");
        System.out.printf("    Total grants disbursed : UGX %,.2f%n",
                CorrectedYouthParticipant.getTotalGrantsDisbursed());
        System.out.println();
    }
}
