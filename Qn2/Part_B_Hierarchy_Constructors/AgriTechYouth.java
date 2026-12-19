/* Qn.2 (b) - third branch of the hierarchy: farm acreage and yield targets. */

public class AgriTechYouth extends YouthBeneficiary {

    private double farmAcreage;
    private double cropYieldTarget;

    public AgriTechYouth(String beneficiaryId, String fullName, String district,
                         double stipend, double farmAcreage, double cropYieldTarget) {
        super(beneficiaryId, fullName, district, stipend);
        this.farmAcreage     = farmAcreage;
        this.cropYieldTarget = cropYieldTarget;
    }

    public double getFarmAcreage()     { return farmAcreage; }
    public double getCropYieldTarget() { return cropYieldTarget; }

    @Override
    public double calculateStipend() {
        return super.calculateStipend() + (farmAcreage * 12_000.0);
    }

    @Override
    public String describe() {
        return "AgriTech (" + farmAcreage + " acres, " + cropYieldTarget + "t target)";
    }
}
