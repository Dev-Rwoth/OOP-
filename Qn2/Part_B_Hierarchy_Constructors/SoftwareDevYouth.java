/* ============================================================================
 * Qn.2 (b) - SUBCLASS HEADER AND PARAMETERISED CONSTRUCTOR
 * ----------------------------------------------------------------------------
 * Demonstrates EXPLICIT CONSTRUCTOR CHAINING WITH super(...).
 *
 * super(...) must be the FIRST executable statement. The parent portion of the
 * object is constructed to completion before any subclass field is touched.
 * Without it the compiler would insert an implicit no-arg super(), which fails
 * here because YouthBeneficiary declares no no-arg constructor.
 * ========================================================================== */

public class SoftwareDevYouth extends YouthBeneficiary {   // <-- CLASS HEADER

    private int    githubRepos;
    private int    deployedApps;
    private String primaryLanguage;

    /* PARAMETERISED CONSTRUCTOR with EXPLICIT super(...) CHAINING */
    public SoftwareDevYouth(String beneficiaryId, String fullName,
                            String district, double stipend,
                            int githubRepos, int deployedApps,
                            String primaryLanguage) {

        /* STEP 1 - chain to the parent. MUST be first. */
        super(beneficiaryId, fullName, district, stipend);

        /* STEP 2 - 'this' disambiguates the shadowed subclass fields. */
        this.githubRepos     = githubRepos;
        this.deployedApps    = deployedApps;
        this.primaryLanguage = primaryLanguage;
    }

    public int    getGithubRepos()     { return githubRepos; }
    public int    getDeployedApps()    { return deployedApps; }
    public String getPrimaryLanguage() { return primaryLanguage; }

    /* super.method() reuses the inherited rule instead of duplicating it. */
    @Override
    public double calculateStipend() {
        return super.calculateStipend()
                + (deployedApps * 45_000.0)
                + (githubRepos  *  5_000.0);
    }

    @Override
    public String describe() {
        return "SoftwareDev (" + primaryLanguage + ", " + githubRepos
                + " repos, " + deployedApps + " apps)";
    }
}
