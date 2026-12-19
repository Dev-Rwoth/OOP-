/* ============================================================================
 * Qn.2 (a) - DRIVER
 * Shows code reuse, hierarchical modelling, and the exact ORDER in which the
 * extends / super / this machinery fires during subclass instantiation.
 * ========================================================================== */

import java.util.ArrayList;

public class PartA_Demo {

    public static void main(String[] args) {

        System.out.println("\n##### 1. CONSTRUCTION ORDER DURING SUBCLASS INSTANTIATION #####\n");
        System.out.println("Creating an AgriTechYouth. Watch the numbered sequence:\n");

        AgriTechYouth agri = new AgriTechYouth(
                "AG-001", "Nakato Sarah", "Gulu", 4.5, 12.0);

        System.out.println("\n  => super(...) ran the PARENT constructor to completion");
        System.out.println("     BEFORE the subclass body began. The parent portion of");
        System.out.println("     the object must exist before the child portion.\n");

        System.out.println("##### 2. 'this' CONSTRUCTOR CHAINING (same class) #####\n");
        System.out.println("Creating a YouthBeneficiary with the NO-ARG constructor:\n");

        YouthBeneficiary generic = new YouthBeneficiary();

        System.out.println("\n  => this(...) delegated to the 3-arg constructor of the");
        System.out.println("     SAME class, which finished first. Note [1] prints LAST.\n");

        System.out.println("##### 3. CODE REUSE: inherited members, declared once #####\n");

        SoftwareDevYouth dev = new SoftwareDevYouth(
                "SD-002", "Okello Brian", "Mbarara", 14, 3, "Java");

        System.out.println();
        /* getFullName(), getDistrict(), getBeneficiaryId() are NOT declared in
           SoftwareDevYouth. They are inherited from YouthBeneficiary. */
        System.out.println("  Inherited getFullName()      : " + dev.getFullName());
        System.out.println("  Inherited getDistrict()      : " + dev.getDistrict());
        System.out.println("  Inherited getBeneficiaryId() : " + dev.getBeneficiaryId());
        System.out.println("  Subclass  getPrimaryLanguage(): " + dev.getPrimaryLanguage());

        System.out.println("\n##### 4. 'super.method()' REUSES rather than DUPLICATES #####\n");

        VocationalArtisanYouth artisan = new VocationalArtisanYouth(
                "VA-003", "Atim Grace", "Lira", 2, 320, "Carpentry");

        System.out.println();
        System.out.printf("  Base rule (parent)        : UGX %,10.2f%n", 80_000.0);
        System.out.printf("  AgriTech    total stipend : UGX %,10.2f  (base + 4.5 acres x 12,000)%n",
                agri.calculateStipend());
        System.out.printf("  SoftwareDev total stipend : UGX %,10.2f  (base + 3 apps + 14 repos)%n",
                dev.calculateStipend());
        System.out.printf("  Artisan     total stipend : UGX %,10.2f  (base + 320 hrs x 1,500)%n",
                artisan.calculateStipend());
        System.out.println("\n  => Each subclass calls super.calculateStipend() to reuse the");
        System.out.println("     base rule, then extends it. The 80,000 base is written ONCE.");

        System.out.println("\n##### 5. HIERARCHICAL MODELLING: one type, many behaviours #####\n");

        ArrayList<YouthBeneficiary> register = new ArrayList<>();
        register.add(agri);
        register.add(dev);
        register.add(artisan);

        System.out.println("  ID         Name             District   Specialisation");
        System.out.println("  " + "-".repeat(78));
        for (YouthBeneficiary b : register) {
            /* ONE declared type. The JVM dispatches describe() and
               calculateStipend() to the ACTUAL subclass at run time. */
            System.out.println("  " + b);
        }

        System.out.println("\n  Stipend payroll run (polymorphic, no if/switch):");
        double payroll = 0.0;
        for (YouthBeneficiary b : register) {
            payroll += b.calculateStipend();
        }
        System.out.printf("  Total monthly payroll: UGX %,.2f%n", payroll);

        System.out.println("\n  => Adding a fourth beneficiary category requires NO change");
        System.out.println("     to this loop. That is hierarchical modelling paying off.");

        System.out.println("\n  Total beneficiaries registered: "
                + YouthBeneficiary.getTotalBeneficiaries());
        System.out.println();
    }
}
