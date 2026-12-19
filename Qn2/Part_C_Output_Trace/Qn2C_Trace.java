/* ============================================================================
 * Qn.2 (c) - DRIVER: produces and explains the exact console output.
 * ========================================================================== */

public class Qn2C_Trace {

    public static void main(String[] args) {

        System.out.println("\n===== THE SNIPPET'S ACTUAL OUTPUT =====\n");

        new AgriYouth();

        System.out.println("\n===== EXECUTION SEQUENCE =====\n");
        System.out.println("  1. new AgriYouth() is invoked.");
        System.out.println("  2. AgriYouth() has no explicit super(...), so the compiler");
        System.out.println("     inserts an implicit super() as its first statement.");
        System.out.println("  3. Beneficiary() runs: Object() first, then Beneficiary's");
        System.out.println("     field initialiser sets its role = \"Youth\",");
        System.out.println("     then its body prints  ->  1:Base");
        System.out.println("  4. Control returns to AgriYouth. ONLY NOW does AgriYouth's");
        System.out.println("     field initialiser set its own role = \"Agripreneur\".");
        System.out.println("  5. AgriYouth's body prints  ->  2:Youth->Agripreneur");

        System.out.println("\n===== WHY: TWO 'role' FIELDS COEXIST IN ONE OBJECT =====\n");

        AgriYouth a = new AgriYouth();
        Beneficiary viaParentRef = a;        // SAME object, parent-typed view

        System.out.println();
        System.out.println("  a.role                 = " + a.role);
        System.out.println("  ((Beneficiary) a).role = " + viaParentRef.role);
        System.out.println();
        System.out.println("  SAME object, TWO different answers.");
        System.out.println("  This is FIELD HIDING (shadowing), NOT overriding.");
        System.out.println("  Field access is resolved by the STATIC type of the");
        System.out.println("  reference at COMPILE time, never by the run-time type.");

        System.out.println("\n===== CONTRAST: METHODS *ARE* OVERRIDDEN =====\n");

        Shadow s = new ShadowChild();
        System.out.println("  s.label      (field,  static binding) = " + s.label);
        System.out.println("  s.getLabel() (method, dynamic binding) = " + s.getLabel());
        System.out.println();
        System.out.println("  => The field yields the PARENT value while the method");
        System.out.println("     yields the CHILD value, from the very same object.");
        System.out.println("     Fields are hidden; methods are overridden.");
        System.out.println();
    }
}
