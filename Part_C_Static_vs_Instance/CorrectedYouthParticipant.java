/* ============================================================================
 * Qn.1 (c) - THE CORRECTED IMPLEMENTATION
 * ----------------------------------------------------------------------------
 * BOTH defects repaired:
 *   FIX 1: totalRegisteredYouths is now 'static'  -> ONE shared copy.
 *   FIX 2: printProgramSummary()  is now 'static' -> callable with NO object.
 *
 * OOP PILLARS RESTORED
 *   ABSTRACTION   - programme-level facts live on the CLASS; youth-level facts
 *                   live on the OBJECT. The model now matches reality.
 *   ENCAPSULATION - the static counters are PRIVATE. Outside code can only
 *                   READ them through static getters, so no rogue function can
 *                   set the national total to 9,999.
 *   INHERITANCE   - static members are inherited by subclasses and still
 *                   resolve to the one shared copy.
 *   POLYMORPHISM  - note that static methods are bound at COMPILE time, so
 *                   they are hidden, not overridden (demonstrated below).
 * ========================================================================== */

public class CorrectedYouthParticipant {

    /* ---- INSTANCE STATE: one copy per youth, on the heap ---- */
    private String nationalId;
    private String fullName;
    private String district;
    private double grantBalance;

    /* ---- CLASS STATE: ONE copy, in the Method Area, alive from class-load ---- */
    private static int    totalRegisteredYouths = 0;
    private static double totalGrantsDisbursed  = 0.0;
    private static final double MAX_GRANT = 2_000_000.0;

    public CorrectedYouthParticipant(String nationalId, String fullName,
                                     String district, double grantBalance) {
        this.nationalId   = nationalId;
        this.fullName     = fullName;
        this.district     = district;
        this.grantBalance = grantBalance;

        totalRegisteredYouths++;               // updates the SINGLE shared copy
        totalGrantsDisbursed += grantBalance;
    }

    /* ---- Instance behaviour: needs an object, operates on one youth ---- */
    public String getNationalId()   { return nationalId; }
    public String getFullName()     { return fullName; }
    public String getDistrict()     { return district; }
    public double getGrantBalance() { return grantBalance; }

    public boolean receiveGrant(double amount) {
        if (amount <= 0 || grantBalance + amount > MAX_GRANT) return false;
        grantBalance         += amount;
        totalGrantsDisbursed += amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("%-14s %-16s %-10s UGX %,10.2f",
                nationalId, fullName, district, grantBalance);
    }

    /* ---- CLASS behaviour: needs NO object, reports on the programme ---- */
    public static int    getTotalRegisteredYouths() { return totalRegisteredYouths; }
    public static double getTotalGrantsDisbursed()  { return totalGrantsDisbursed; }

    public static void printProgramSummary() {
        System.out.println("  +--------------------------------------------+");
        System.out.println("  |  YouthSkilz Uganda - PROGRAMME SUMMARY     |");
        System.out.println("  +--------------------------------------------+");
        System.out.printf ("  |  Registered youths : %-21d |%n", totalRegisteredYouths);
        System.out.printf ("  |  Grants disbursed  : UGX %,-17.2f |%n", totalGrantsDisbursed);
        System.out.println("  +--------------------------------------------+");
    }
}
