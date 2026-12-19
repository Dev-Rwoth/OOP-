/* ============================================================================
 * Qn.2 (b) - PARENT CLASS HEADER AND PARAMETERISED CONSTRUCTOR
 * ----------------------------------------------------------------------------
 * Demonstrates FIELD DISAMBIGUATION WITH 'this'.
 *
 * Every constructor parameter below is deliberately given the SAME NAME as its
 * corresponding field. Inside the constructor the parameter SHADOWS the field,
 * so the bare name 'fullName' refers to the parameter. 'this.fullName' is the
 * only way to reach the field. Omitting 'this.' would make the assignment a
 * silent no-op that leaves the field null.
 * ========================================================================== */

public class YouthBeneficiary {               // <-- CLASS HEADER

    protected String beneficiaryId;
    protected String fullName;
    protected String district;
    protected double stipend;

    /* PARAMETERISED CONSTRUCTOR */
    public YouthBeneficiary(String beneficiaryId, String fullName,
                            String district, double stipend) {

        this.beneficiaryId = beneficiaryId;   // this.field = parameter
        this.fullName      = fullName;
        this.district      = district;
        this.stipend       = stipend;
    }

    public String getBeneficiaryId() { return beneficiaryId; }
    public String getFullName()      { return fullName; }
    public String getDistrict()      { return district; }
    public double getStipend()       { return stipend; }

    public double calculateStipend() { return stipend; }

    public String describe() { return "Generic Youth Beneficiary"; }

    @Override
    public String toString() {
        return String.format("%-8s %-15s %-9s UGX %,9.2f  %s",
                beneficiaryId, fullName, district, calculateStipend(), describe());
    }
}
