/* ============================================================================
 * Qn.1 (b) - SECOND SUBCLASS, included to PROVE polymorphism.
 * ----------------------------------------------------------------------------
 * A mentor IS-A Participant but is NOT GrantEligible - mentors draw a
 * facilitation fee, not a seed-capital micro-grant. The type system enforces
 * that distinction; procedural code could not.
 * ========================================================================== */

public class MentorParticipant extends Participant {

    private String specialisation;
    private int    yearsExperience;
    private int    cohortsMentored;

    public MentorParticipant(String nationalId, String fullName, int age,
                             String district, String specialisation, int yearsExperience) {
        super(nationalId, fullName, age, district);
        this.specialisation  = specialisation;
        this.yearsExperience = yearsExperience;
        this.cohortsMentored = 0;
    }

    public String getSpecialisation()  { return specialisation; }
    public int    getYearsExperience() { return yearsExperience; }
    public int    getCohortsMentored() { return cohortsMentored; }
    public void   incrementCohorts()   { cohortsMentored++; }

    /* SAME method name as YouthParticipant, COMPLETELY different rule.
       This is run-time polymorphism. */
    @Override
    public double calculateStipend() {
        return 400_000.0 + (yearsExperience * 25_000.0) + (cohortsMentored * 50_000.0);
    }

    @Override
    public String getRoleDescription() {
        return "Mentor - " + specialisation + " (" + yearsExperience + " yrs)";
    }

    @Override
    public String toString() {
        return String.format("%s %-10s   mentor   UGX %,10.2f  FACILITATOR",
                super.toString(), specialisation, calculateStipend());
    }
}
