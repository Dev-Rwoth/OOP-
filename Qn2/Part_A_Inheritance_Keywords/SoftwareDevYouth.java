/* ============================================================================
 * Qn.2 (a) - SUBCLASS: manages GitHub repositories and deployed apps.
 * ========================================================================== */

public class SoftwareDevYouth extends YouthBeneficiary {

    private int    githubRepos;
    private int    deployedApps;
    private String primaryLanguage;

    public SoftwareDevYouth(String beneficiaryId, String fullName, String district,
                            int githubRepos, int deployedApps, String primaryLanguage) {

        super(beneficiaryId, fullName, district);   // parent part built first

        System.out.println("   [4] SoftwareDevYouth constructor body starts");

        this.githubRepos     = githubRepos;
        this.deployedApps    = deployedApps;
        this.primaryLanguage = primaryLanguage;

        System.out.println("   [5] SoftwareDevYouth subclass fields initialised");
    }

    public int    getGithubRepos()     { return githubRepos; }
    public int    getDeployedApps()    { return deployedApps; }
    public String getPrimaryLanguage() { return primaryLanguage; }

    @Override
    public double calculateStipend() {
        return super.calculateStipend() + (deployedApps * 45_000.0)
                                        + (githubRepos  *  5_000.0);
    }

    @Override
    public String describe() {
        return "SoftwareDev Youth - " + githubRepos + " repos, "
                + deployedApps + " apps (" + primaryLanguage + ")";
    }
}
