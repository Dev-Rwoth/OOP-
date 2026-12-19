/* ============================================================================
 * Qn.2 (a) - SUBCLASS: manages workshop toolkits and apprenticeship hours.
 * ========================================================================== */

public class VocationalArtisanYouth extends YouthBeneficiary {

    private int    toolkitCount;
    private int    apprenticeshipHours;
    private String trade;

    public VocationalArtisanYouth(String beneficiaryId, String fullName, String district,
                                  int toolkitCount, int apprenticeshipHours, String trade) {

        super(beneficiaryId, fullName, district);

        System.out.println("   [4] VocationalArtisanYouth constructor body starts");

        this.toolkitCount        = toolkitCount;
        this.apprenticeshipHours = apprenticeshipHours;
        this.trade               = trade;

        System.out.println("   [5] VocationalArtisanYouth subclass fields initialised");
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
        return "Vocational Artisan - " + trade + ", " + apprenticeshipHours + " hrs";
    }
}
