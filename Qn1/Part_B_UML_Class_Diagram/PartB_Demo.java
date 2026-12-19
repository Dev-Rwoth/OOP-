/* ============================================================================
 * Qn.1 (b) - DRIVER: proves the UML model works and shows all four pillars.
 * ========================================================================== */

import java.util.ArrayList;

public class PartB_Demo {

    public static void main(String[] args) {

        System.out.println("\n========== YouthSkilz Uganda : COHORT MANAGEMENT ==========\n");

        /* ---------- 1. ENCAPSULATION + AGGREGATION ---------- */
        SkillingCohort gulu = new SkillingCohort(
                "CH-GUL-001", "Gulu Tailoring Cohort A", "Tailoring",
                "Northern Hub", "Mr. Ojok Patrick", 5);

        YouthParticipant y1 = new YouthParticipant("CM900121ABCD", "Nakato Sarah",  22, "Gulu", "Tailoring", "0772111222");
        YouthParticipant y2 = new YouthParticipant("CF880456EFGH", "Okello Brian",  25, "Gulu", "Tailoring", "0701333444");
        YouthParticipant y3 = new YouthParticipant("CM010789IJKL", "Atim Grace",    19, "Gulu", "Tailoring", "0781555666");
        YouthParticipant y4 = new YouthParticipant("CF950222MNOP", "Opio Daniel",   27, "Gulu", "Welding",   "0752777888");

        System.out.println("Enrol Nakato : " + gulu.enrolParticipant(y1));
        System.out.println("Enrol Okello : " + gulu.enrolParticipant(y2));
        System.out.println("Enrol Atim   : " + gulu.enrolParticipant(y3));
        System.out.println("Enrol Nakato AGAIN (duplicate blocked) : " + gulu.enrolParticipant(y1));
        System.out.println("Enrol Opio (wrong skill track blocked)  : " + gulu.enrolParticipant(y4));

        /* ---------- 2. ABSTRACTION over the attendance array ---------- */
        y1.markAttendance(0, 55, true);   // 56/60 sessions
        y2.markAttendance(0, 47, true);   // 48/60
        y3.markAttendance(0, 20, true);   // 21/60  -> below the 75% threshold

        System.out.println("\n--- Attendance computed from the hidden boolean[60] ---");
        System.out.printf("Nakato %.1f%%   Okello %.1f%%   Atim %.1f%%%n",
                y1.calculateAttendanceRate(), y2.calculateAttendanceRate(), y3.calculateAttendanceRate());

        /* ---------- 3. POLYMORPHIC DISBURSEMENT via the interface ---------- */
        gulu.fundGrantPool(1_500_000.0);
        System.out.println("\n--- Disbursing UGX 400,000 each from a 1,500,000 pool ---");
        double paid = gulu.disburseGrants(400_000.0);
        System.out.printf("Total disbursed: UGX %,.2f  (Atim skipped: attendance < 75%%)%n", paid);
        System.out.printf("Pool remaining : UGX %,.2f%n", gulu.getCohortGrantPool());

        /* ---------- 4. COHORT REPORT ---------- */
        System.out.println("\n" + gulu.generateCohortReport());

        /* ---------- 5. POLYMORPHISM ACROSS PARTICIPANT TYPES ---------- */
        System.out.println("--- One loop, one Participant reference, many behaviours ---\n");

        MentorParticipant m1 = new MentorParticipant(
                "CM751010QRST", "Ojok Patrick", 41, "Gulu", "Tailoring", 12);

        ArrayList<Participant> everyone = new ArrayList<>();
        everyone.add(y1);
        everyone.add(y2);
        everyone.add(y3);
        everyone.add(m1);

        for (Participant p : everyone) {
            /* SAME call. The JVM dispatches to YouthParticipant.calculateStipend()
               or MentorParticipant.calculateStipend() depending on the ACTUAL
               object type. No if/else, no switch - this is polymorphism. */
            System.out.printf("%-16s %-32s stipend UGX %,10.2f%n",
                    p.getFullName(), p.getRoleDescription(), p.calculateStipend());
        }

        /* ---------- 6. STATIC (CLASS-LEVEL) PROGRAMME TOTALS ---------- */
        System.out.println("\n--- Class-level counters (shared, not per object) ---");
        YouthParticipant.printProgramSummary();
        System.out.println("  Total cohorts     : " + SkillingCohort.getTotalCohorts());
        System.out.println("  Total participants: " + Participant.getTotalParticipants()
                           + "  (youths + mentors)");
        System.out.println();
    }
}
