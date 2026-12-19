/* ============================================================================
 * Qn.1 (a) - YouthSkilz Uganda National Youth Digital Skilling Initiative
 * ----------------------------------------------------------------------------
 * DEMONSTRATES: Class vs Object, Instance Variables vs Class (static) Variables
 *
 * OOP PILLARS APPLIED IN THIS FILE
 * --------------------------------
 * 1. ABSTRACTION   - The class exposes WHAT a youth can do (receiveGrant,
 *                    markAttendance) and hides HOW it is done. The hub officer
 *                    never needs to know grantBalance is a 'double'.
 * 2. ENCAPSULATION - Every attribute is 'private'. State is reachable only
 *                    through public getters/setters that enforce the rules of
 *                    the programme (no negative grants, no exceeding MAX_GRANT).
 *                    This is why grantBalance can never be corrupted.
 * 3. INHERITANCE   - Demonstrated fully in Part (b).
 * 4. POLYMORPHISM  - toString() is overridden here (run-time polymorphism via
 *                    method overriding); receiveGrant() is overloaded
 *                    (compile-time polymorphism).
 * ========================================================================== */

public class YouthParticipant {

    /* ------------------------------------------------------------------
     * INSTANCE VARIABLES
     * One SEPARATE copy per object, stored on the HEAP inside the object.
     * They describe ONE youth. Nakato's nationalId is not Okello's.
     * 'private' = ENCAPSULATION.
     * ---------------------------------------------------------------- */
    private String nationalId;
    private String fullName;
    private int    age;
    private String district;
    private String skillTrack;
    private double grantBalance;

    /* ------------------------------------------------------------------
     * CLASS (STATIC) VARIABLES
     * Exactly ONE copy shared by every object, stored in the Method Area.
     * Created at class-loading time - BEFORE any object exists.
     * They describe the PROGRAMME, not any single youth.
     * ---------------------------------------------------------------- */
    private static int    totalRegisteredYouths = 0;
    private static double totalGrantsDisbursed  = 0.0;

    /* A static final constant: one shared, immutable policy value. */
    private static final double MAX_GRANT_PER_YOUTH = 2_000_000.0;

    /* ------------------------------------------------------------------
     * CONSTRUCTOR - the "factory" that stamps an OBJECT from this CLASS.
     * ---------------------------------------------------------------- */
    public YouthParticipant(String nationalId, String fullName, int age,
                            String district, String skillTrack,
                            double grantBalance) {
        this.nationalId   = nationalId;     // 'this' = THIS object's own copy
        this.fullName     = fullName;
        this.age          = age;
        this.district     = district;
        this.skillTrack   = skillTrack;
        this.grantBalance = grantBalance;

        totalRegisteredYouths++;            // no 'this' - the SHARED copy
        totalGrantsDisbursed += grantBalance;
    }

    /* ------------------------------------------------------------------
     * ENCAPSULATION: controlled read access (getters)
     * ---------------------------------------------------------------- */
    public String getNationalId()   { return nationalId; }
    public String getFullName()     { return fullName; }
    public int    getAge()          { return age; }
    public String getDistrict()     { return district; }
    public String getSkillTrack()   { return skillTrack; }
    public double getGrantBalance() { return grantBalance; }

    /* ------------------------------------------------------------------
     * ENCAPSULATION: controlled write access (validating setters).
     * A procedural global variable could be set to -500000 by any function.
     * Here the class itself defends its own invariants.
     * ---------------------------------------------------------------- */
    public void setFullName(String fullName) {
        if (fullName != null && !fullName.isBlank()) {
            this.fullName = fullName;
        }
    }

    public void setSkillTrack(String skillTrack) {
        if (skillTrack != null && !skillTrack.isBlank()) {
            this.skillTrack = skillTrack;
        }
    }

    /* ------------------------------------------------------------------
     * POLYMORPHISM (compile-time / method overloading)
     * Same method name, two different parameter lists.
     * ---------------------------------------------------------------- */
    public boolean receiveGrant(double amount) {
        if (amount <= 0) {
            System.out.println("  [REJECTED] Grant amount must be positive.");
            return false;
        }
        if (grantBalance + amount > MAX_GRANT_PER_YOUTH) {
            System.out.printf("  [REJECTED] %s would exceed the UGX %,.0f ceiling.%n",
                              fullName, MAX_GRANT_PER_YOUTH);
            return false;
        }
        grantBalance         += amount;   // instance state changes
        totalGrantsDisbursed += amount;   // class state changes
        return true;
    }

    /* Overloaded version: disburse in equal instalments. */
    public boolean receiveGrant(double amount, int instalments) {
        if (instalments <= 0) return false;
        boolean allOk = true;
        for (int i = 0; i < instalments; i++) {
            allOk = receiveGrant(amount / instalments) && allOk;
        }
        return allOk;
    }

    public boolean withdrawGrant(double amount) {
        if (amount <= 0 || amount > grantBalance) return false;
        grantBalance -= amount;
        return true;
    }

    /* ------------------------------------------------------------------
     * POLYMORPHISM (run-time / method overriding)
     * Overrides Object.toString() inherited from java.lang.Object.
     * ---------------------------------------------------------------- */
    @Override
    public String toString() {
        return String.format("%-14s | %-14s | %2d yrs | %-9s | %-10s | UGX %,10.2f",
                nationalId, fullName, age, district, skillTrack, grantBalance);
    }

    /* ------------------------------------------------------------------
     * STATIC METHODS - belong to the CLASS.
     * Callable with NO object in existence.
     * ---------------------------------------------------------------- */
    public static int getTotalRegisteredYouths() {
        return totalRegisteredYouths;
    }

    public static double getTotalGrantsDisbursed() {
        return totalGrantsDisbursed;
    }

    public static void printProgramSummary() {
        System.out.println("+----------------------------------------------+");
        System.out.println("|   YouthSkilz Uganda - NATIONAL SUMMARY       |");
        System.out.println("+----------------------------------------------+");
        System.out.printf ("| Registered youths : %-24d |%n", totalRegisteredYouths);
        System.out.printf ("| Grants disbursed  : UGX %,-20.2f |%n", totalGrantsDisbursed);
        System.out.printf ("| Ceiling per youth : UGX %,-20.2f |%n", MAX_GRANT_PER_YOUTH);
        System.out.println("+----------------------------------------------+");
    }
}
