/* ============================================================================
 * Qn.1 (b) - CORE DOMAIN CLASS #1 : YouthParticipant
 * ----------------------------------------------------------------------------
 * Direct Java realisation of the UML class diagram.
 *
 * PILLARS:
 *   ABSTRACTION   - exposes markAttendance()/isEligibleForGrant(); hides the
 *                   boolean[] attendance array and the percentage arithmetic.
 *   ENCAPSULATION - all attributes private; grantBalance mutable only through
 *                   receiveGrant()/withdrawGrant(), which enforce the ceiling
 *                   and the no-overdraw rule.
 *   INHERITANCE   - "extends Participant": reuses nationalId, fullName, age,
 *                   district, isActive, registrationDate and their accessors.
 *   POLYMORPHISM  - overrides calculateStipend(), getRoleDescription() and
 *                   toString(); overloads markAttendance().
 * ========================================================================== */

public class YouthParticipant extends Participant implements GrantEligible {

    /* ---- INSTANCE VARIABLES (one copy per youth) ---- */
    private String    skillTrack;
    private double    grantBalance;
    private boolean[] attendanceRecord;
    private String    mobileMoneyNumber;

    /* ---- CLASS VARIABLES (one copy for the whole programme) ---- */
    private static int    totalRegisteredYouths = 0;
    private static double totalGrantsDisbursed  = 0.0;
    private static final double MAX_GRANT     = 2_000_000.0;
    private static final int    TOTAL_SESSIONS = 60;

    public YouthParticipant(String nationalId, String fullName, int age,
                            String district, String skillTrack) {
        super(nationalId, fullName, age, district);   // INHERITANCE: parent ctor
        this.skillTrack        = skillTrack;
        this.grantBalance      = 0.0;
        this.attendanceRecord  = new boolean[TOTAL_SESSIONS];
        this.mobileMoneyNumber = "";
        totalRegisteredYouths++;
    }

    public YouthParticipant(String nationalId, String fullName, int age,
                            String district, String skillTrack, String mobileMoneyNumber) {
        this(nationalId, fullName, age, district, skillTrack);  // constructor chaining
        this.mobileMoneyNumber = mobileMoneyNumber;
    }

    /* ---- ENCAPSULATED ACCESSORS ---- */
    public String getSkillTrack()                 { return skillTrack; }
    public void   setSkillTrack(String skillTrack) {
        if (skillTrack != null && !skillTrack.isBlank()) this.skillTrack = skillTrack;
    }
    public String getMobileMoneyNumber()          { return mobileMoneyNumber; }
    public void   setMobileMoneyNumber(String n)  { this.mobileMoneyNumber = n; }

    @Override
    public double getGrantBalance() { return grantBalance; }

    /* ---- ATTENDANCE (abstraction over the boolean[]) ---- */
    public void markAttendance(int session, boolean present) {
        if (session >= 0 && session < attendanceRecord.length) {
            attendanceRecord[session] = present;
        }
    }

    /* POLYMORPHISM (overloading): mark a run of consecutive sessions. */
    public void markAttendance(int fromSession, int toSession, boolean present) {
        for (int s = fromSession; s <= toSession; s++) markAttendance(s, present);
    }

    public double calculateAttendanceRate() {
        int present = 0;
        for (boolean b : attendanceRecord) if (b) present++;
        return (present * 100.0) / attendanceRecord.length;
    }

    /* ---- GrantEligible CONTRACT ---- */
    @Override
    public boolean isEligibleForGrant() {
        return isActive && calculateAttendanceRate() >= MINIMUM_ATTENDANCE_RATE;
    }

    @Override
    public boolean receiveGrant(double amount) {
        if (amount <= 0)                        return false;
        if (grantBalance + amount > MAX_GRANT)  return false;
        grantBalance         += amount;
        totalGrantsDisbursed += amount;
        return true;
    }

    public boolean withdrawGrant(double amount) {
        if (amount <= 0 || amount > grantBalance) return false;
        grantBalance -= amount;
        return true;
    }

    /* ---- POLYMORPHIC OVERRIDES of the abstract superclass ---- */
    @Override
    public double calculateStipend() {
        double rate = calculateAttendanceRate();
        if (rate >= 90.0) return 150_000.0;
        if (rate >= 75.0) return 100_000.0;
        if (rate >= 50.0) return  50_000.0;
        return 0.0;
    }

    @Override
    public String getRoleDescription() {
        return "Youth Trainee - " + skillTrack;
    }

    @Override
    public String toString() {
        return String.format("%s %-10s %6.1f%% UGX %,10.2f  %s",
                super.toString(), skillTrack, calculateAttendanceRate(),
                grantBalance, eligibilityStatus());
    }

    /* ---- STATIC MEMBERS ---- */
    public static int    getTotalRegisteredYouths() { return totalRegisteredYouths; }
    public static double getTotalGrantsDisbursed()  { return totalGrantsDisbursed; }

    public static void printProgramSummary() {
        System.out.println("  Registered youths : " + totalRegisteredYouths);
        System.out.printf ("  Grants disbursed  : UGX %,.2f%n", totalGrantsDisbursed);
    }
}
