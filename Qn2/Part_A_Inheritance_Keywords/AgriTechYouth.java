/* ============================================================================
 * Qn.2 (a) - SUBCLASS: manages farm acreage and crop yield targets.
 * 'extends' establishes the IS-A relationship and inherits the parent's
 * members; 'super' reaches the parent; 'this' disambiguates locally.
 * ========================================================================== */

public class AgriTechYouth extends YouthBeneficiary {

    private double farmAcreage;
    private double cropYieldTarget;   // tonnes

    public AgriTechYouth(String beneficiaryId, String fullName, String district,
                         double farmAcreage, double cropYieldTarget) {

        /* 'super(...)' EXPLICITLY invokes the parent's parameterised
           constructor. It MUST be the first statement: the parent portion of
           the object must be fully built before the child portion exists. */
        super(beneficiaryId, fullName, district);

        System.out.println("   [4] AgriTechYouth constructor body starts");

        this.farmAcreage     = farmAcreage;      // 'this' disambiguates
        this.cropYieldTarget = cropYieldTarget;

        System.out.println("   [5] AgriTechYouth subclass fields initialised");
    }

    public double getFarmAcreage()     { return farmAcreage; }
    public double getCropYieldTarget() { return cropYieldTarget; }

    /* METHOD OVERRIDING + 'super' to REUSE rather than duplicate the base rule. */
    @Override
    public double calculateStipend() {
        double base = super.calculateStipend();      // reuse the parent logic
        return base + (farmAcreage * 12_000.0);      // then extend it
    }

    @Override
    public String describe() {
        return "AgriTech Youth - " + farmAcreage + " acres, target "
                + cropYieldTarget + "t";
    }
}
