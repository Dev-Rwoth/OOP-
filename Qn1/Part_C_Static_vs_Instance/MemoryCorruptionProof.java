/* ============================================================================
 * Qn.1 (c) - RUNTIME / MEMORY PROOF
 * ----------------------------------------------------------------------------
 * This version COMPILES (the counter is public and the method is static-free
 * only where it must be) purely so we can OBSERVE the memory damage that
 * declaring a class-level counter as an instance variable causes.
 *
 * OOP PILLAR VIOLATED: ABSTRACTION.
 *   The model says "a youth HAS a national registration total". That is false
 *   in the real world. A wrong abstraction produces wrong memory layout, and
 *   wrong memory layout produces wrong numbers - silently.
 * ========================================================================== */

public class MemoryCorruptionProof {

    /* ---- The BROKEN design: counter as an INSTANCE variable ---- */
    static class BrokenYouth {
        private String nationalId;
        int totalRegisteredYouths = 0;     // one copy PER OBJECT  <-- the bug

        BrokenYouth(String nationalId) {
            this.nationalId = nationalId;
            totalRegisteredYouths++;       // increments only this object's copy
        }
    }

    /* ---- The CORRECT design: counter as a CLASS variable ---- */
    static class CorrectYouth {
        private String nationalId;
        static int totalRegisteredYouths = 0;   // ONE copy for all objects

        CorrectYouth(String nationalId) {
            this.nationalId = nationalId;
            totalRegisteredYouths++;            // increments the shared copy
        }
    }

    public static void main(String[] args) {

        System.out.println("\n######## BROKEN: counter as an INSTANCE variable ########\n");

        BrokenYouth b1 = new BrokenYouth("CM001");
        BrokenYouth b2 = new BrokenYouth("CM002");
        BrokenYouth b3 = new BrokenYouth("CM003");

        System.out.println("Three youths were registered. Each object reports:");
        System.out.println("  b1.totalRegisteredYouths = " + b1.totalRegisteredYouths);
        System.out.println("  b2.totalRegisteredYouths = " + b2.totalRegisteredYouths);
        System.out.println("  b3.totalRegisteredYouths = " + b3.totalRegisteredYouths);
        System.out.println("\n  EXPECTED 3 -- GOT 1 from every object.");
        System.out.println("  The national total is UNRECOVERABLE: it was never");
        System.out.println("  accumulated anywhere. 3 separate counters each hold 1.");

        System.out.println("\n  MEMORY COST at national scale:");
        int youths = 50_000;
        System.out.printf("    %,d youths x 4 bytes (int) = %,d bytes (~%.0f KB)%n",
                youths, youths * 4, (youths * 4) / 1024.0);
        System.out.println("    ...of 100% redundant data, storing the same");
        System.out.println("    conceptual value 50,000 times, all of them WRONG.");

        System.out.println("\n  GARBAGE-COLLECTION HAZARD:");
        b1 = null;                       // youth object becomes unreachable
        System.gc();                     // its counter copy dies with it
        System.out.println("    b1 dereferenced -> its counter is gone forever.");
        System.out.println("    Programme statistics now depend on OBJECT LIFETIME.");

        System.out.println("\n######## CORRECT: counter as a CLASS variable ########\n");

        /* Static state is alive BEFORE any object exists. */
        System.out.println("Before any object is created: "
                + CorrectYouth.totalRegisteredYouths);

        CorrectYouth c1 = new CorrectYouth("CM001");
        CorrectYouth c2 = new CorrectYouth("CM002");
        CorrectYouth c3 = new CorrectYouth("CM003");

        System.out.println("\nAfter registering three youths, every route reports:");
        System.out.println("  CorrectYouth.totalRegisteredYouths = " + CorrectYouth.totalRegisteredYouths);
        System.out.println("  c1 sees = " + c1.totalRegisteredYouths);
        System.out.println("  c2 sees = " + c2.totalRegisteredYouths);
        System.out.println("  c3 sees = " + c3.totalRegisteredYouths);

        c1 = null;
        System.gc();
        System.out.println("\nAfter c1 is garbage-collected, the total survives: "
                + CorrectYouth.totalRegisteredYouths);
        System.out.println("  => Class state lives in the Method Area, independent");
        System.out.println("     of any object's lifetime. Single source of truth.");

        System.out.println("\n######## NULL REFERENCE HAZARD ########\n");

        CorrectYouth notCreated = null;      // declared, never instantiated
        try {
            System.out.println(notCreated.nationalId);   // instance access on null
        } catch (NullPointerException e) {
            System.out.println("  Caught NullPointerException:");
            System.out.println("    Calling an INSTANCE member before instantiation");
            System.out.println("    fails at runtime. A STATIC member would not.");
        }
        System.out.println();
    }
}
