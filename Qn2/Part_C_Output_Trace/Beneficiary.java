/* ============================================================================
 * Qn.2 (c) - THE EXAM SNIPPET, REPRODUCED VERBATIM
 * ----------------------------------------------------------------------------
 * Both classes are package-private exactly as written in the question paper.
 * Nothing has been altered: the field declarations, the constructors and the
 * println statements are character-for-character as printed.
 *
 * NOTE: the snippet as printed contains NO main() method, so on its own it
 * produces NO output whatsoever. Qn2C_Trace.java supplies the entry point.
 * ========================================================================== */

class Beneficiary {
    String role = "Youth";

    Beneficiary() {
        System.out.println("1:Base");
    }
}

class AgriYouth extends Beneficiary {
    String role = "Agripreneur";

    AgriYouth() {
        System.out.println("2:" + super.role + "->" + this.role);
    }
}

/* ---- Helper pair used to contrast field hiding with method overriding ---- */

class Shadow {
    String label = "PARENT-field";
    String getLabel() { return "PARENT-method"; }
}

class ShadowChild extends Shadow {
    String label = "CHILD-field";
    @Override String getLabel() { return "CHILD-method"; }
}
