/* Qn.2 (b) - third subclass: workshop toolkits and apprenticeship hours. */

public class VocationalArtisanYouth extends YouthBeneficiary {

    private int    toolkitCount;
    private int    apprenticeshipHours;
    private String trade;

    public VocationalArtisanYouth(String beneficiaryId, String fullName, String district,
                                  double stipend, int toolkitCount,
                                  int apprenticeshipHours, String trade) {
        super(beneficiaryId, fullName, district, stipend);
        this.toolkitCount        = toolkitCount;
        this.apprenticeshipHours = apprenticeshipHours;
        this.trade               = trade;
    }

    public int    getToolkitCount()        { return toolkitCount; }
    public int    getApprenticeshipHours() { return apprenticeshipHours; }
    public String getTrade()               { return trade; }

    @Override
    public double calculateStipend() {
        return super.calculateStipend() + (apprenticeshipHours * 1_500.0);
    }

    @Override
    public String describe() {
        return "Vocational (" + trade + ", " + apprenticeshipHours + " hrs)";
    }
}
