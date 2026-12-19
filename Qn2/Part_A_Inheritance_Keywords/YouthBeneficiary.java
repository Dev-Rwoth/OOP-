/* ============================================================================
 * Qn.2 (a) - PARENT CLASS
 * ----------------------------------------------------------------------------
 * Demonstrates the roles of 'extends', 'super' and 'this' during subclass
 * instantiation and method invocation.
 *
 * CODE REUSE: beneficiaryId, fullName and district are declared ONCE here.
 * All three subclasses inherit them instead of re-declaring them, so a change
 * to the common profile is made in exactly one place.
 * ========================================================================== */

public class YouthBeneficiary {

    protected String beneficiaryId;   // visible to subclasses
    protected String fullName;
    protected String district;
    private   double stipend;         // private: NOT inherited for direct access

    private static int totalBeneficiaries = 0;

    /* No-argument constructor. */
    public YouthBeneficiary() {
        /* 'this(...)' delegates to another constructor of the SAME class.
           It must be the first statement, and cannot coexist with super(). */
        this("UNASSIGNED", "Unknown", "Unspecified");
        System.out.println("   [1] YouthBeneficiary() no-arg constructor finished");
    }

    /* Parameterised constructor. */
    public YouthBeneficiary(String beneficiaryId, String fullName, String district) {
        /* An implicit super() to Object() is inserted here by the compiler. */
        System.out.println("   [2] YouthBeneficiary(String,String,String) body starts");

        /* 'this' DISAMBIGUATES: the parameter 'fullName' shadows the field
           'fullName'. Without 'this.', the assignment would be a no-op. */
        this.beneficiaryId = beneficiaryId;
        this.fullName      = fullName;
        this.district      = district;
        this.stipend       = 0.0;

        totalBeneficiaries++;
        System.out.println("   [3] YouthBeneficiary fields initialised for " + fullName);
    }

    public String getBeneficiaryId() { return beneficiaryId; }
    public String getFullName()      { return fullName; }
    public String getDistrict()      { return district; }
    public double getStipend()       { return stipend; }

    protected void setStipend(double stipend) {
        if (stipend >= 0) this.stipend = stipend;
    }

    /* Base stipend rule. Subclasses OVERRIDE this and may call it via super. */
    public double calculateStipend() {
        return 80_000.0;
    }

    public String describe() {
        return "Youth Beneficiary";
    }

    /* Overridden by subclasses; demonstrates run-time dispatch. */
    @Override
    public String toString() {
        return String.format("%-10s %-16s %-10s %s",
                beneficiaryId, fullName, district, describe());
    }

    public static int getTotalBeneficiaries() { return totalBeneficiaries; }
}
