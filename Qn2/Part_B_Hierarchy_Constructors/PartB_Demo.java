/* ============================================================================
 * Qn.2 (b) - DRIVER: proves the hierarchy and the constructor chain.
 * ========================================================================== */

import java.util.ArrayList;

public class PartB_Demo {

    public static void main(String[] args) {

        System.out.println("\n===== INHERITANCE HIERARCHY =====\n");
        System.out.println("                    YouthBeneficiary");
        System.out.println("                           |");
        System.out.println("        +------------------+------------------+");
        System.out.println("        |                  |                  |");
        System.out.println("  AgriTechYouth    SoftwareDevYouth   VocationalArtisanYouth");
        System.out.println();

        SoftwareDevYouth dev = new SoftwareDevYouth(
                "SD-002", "Okello Brian", "Mbarara", 80_000.0, 14, 3, "Java");

        AgriTechYouth agri = new AgriTechYouth(
                "AG-001", "Nakato Sarah", "Gulu", 80_000.0, 4.5, 12.0);

        VocationalArtisanYouth art = new VocationalArtisanYouth(
                "VA-003", "Atim Grace", "Lira", 80_000.0, 2, 320, "Carpentry");

        System.out.println("===== CONSTRUCTOR CHAINING RESULT =====\n");
        System.out.println("Fields set by super(...) in the PARENT:");
        System.out.println("  beneficiaryId = " + dev.getBeneficiaryId());
        System.out.println("  fullName      = " + dev.getFullName());
        System.out.println("  district      = " + dev.getDistrict());
        System.out.println("  stipend       = " + dev.getStipend());
        System.out.println("\nFields set by 'this.' in the SUBCLASS:");
        System.out.println("  githubRepos     = " + dev.getGithubRepos());
        System.out.println("  deployedApps    = " + dev.getDeployedApps());
        System.out.println("  primaryLanguage = " + dev.getPrimaryLanguage());
        System.out.println("\n  => Every field is correctly populated. Had 'this.' been");
        System.out.println("     omitted, the subclass fields would all be 0 / null.");

        System.out.println("\n===== POLYMORPHIC STIPEND RUN =====\n");
        ArrayList<YouthBeneficiary> register = new ArrayList<>();
        register.add(agri);
        register.add(dev);
        register.add(art);

        double payroll = 0.0;
        for (YouthBeneficiary b : register) {
            System.out.println("  " + b);
            payroll += b.calculateStipend();
        }
        System.out.printf("%n  Total payroll: UGX %,.2f%n%n", payroll);
    }
}
