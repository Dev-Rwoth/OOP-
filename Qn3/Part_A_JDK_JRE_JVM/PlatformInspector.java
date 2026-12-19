/* ============================================================================
 * Qn.3 (a) - JDK vs JRE vs JVM, and the five execution phases
 * ----------------------------------------------------------------------------
 * This program inspects the JVM it is actually running inside, so the
 * distinctions are demonstrated rather than merely asserted.
 *
 * Kampala FinTech teller terminal: the SAME TellerApp.class file is shipped to
 * Windows desktop branches, Linux cloud servers and macOS developer laptops.
 * Only the JVM differs per platform - that is Write Once, Run Anywhere.
 * ========================================================================== */

public class PlatformInspector {

    public static void main(String[] args) {

        System.out.println("\n============================================================");
        System.out.println("  JDK / JRE / JVM - INSPECTING THE LIVE RUNTIME");
        System.out.println("============================================================\n");

        System.out.println("  THE PLATFORM THIS TELLER TERMINAL IS RUNNING ON");
        System.out.println("  ---------------------------------------------------------");
        System.out.printf ("   Operating system   : %s %s (%s)%n",
                System.getProperty("os.name"),
                System.getProperty("os.version"),
                System.getProperty("os.arch"));
        System.out.printf ("   JVM name           : %s%n", System.getProperty("java.vm.name"));
        System.out.printf ("   JVM vendor         : %s%n", System.getProperty("java.vm.vendor"));
        System.out.printf ("   JVM version        : %s%n", System.getProperty("java.vm.version"));
        System.out.printf ("   Java runtime (JRE) : %s%n", System.getProperty("java.runtime.version"));
        System.out.printf ("   Java language spec : %s%n", System.getProperty("java.specification.version"));

        System.out.println("\n   => The .class file is IDENTICAL on Windows, Linux and macOS.");
        System.out.println("      Only the three lines above change. The JVM is the");
        System.out.println("      platform-specific layer; the bytecode is not.");

        System.out.println("\n  WHAT EACH ACRONYM CONTAINS");
        System.out.println("  ---------------------------------------------------------");
        System.out.println("   JDK = JRE + development tools (javac, javap, jdb, jar)");
        System.out.println("   JRE = JVM + core class libraries (java.lang, java.util ...)");
        System.out.println("   JVM = the execution engine only");
        System.out.println();
        System.out.println("   JDK  ( JRE  ( JVM ) )     <- strict containment");
        System.out.println();
        System.out.println("   Branch teller terminals need only the JRE to RUN the app.");
        System.out.println("   Junior engineers need the full JDK to COMPILE it.");

        System.out.println("\n  PROOF: THE COMPILER IS NOT NEEDED AT RUN TIME");
        System.out.println("  ---------------------------------------------------------");
        /* javax.tools.ToolProvider.getSystemJavaCompiler() returns null on a
           JRE-only installation and non-null on a full JDK. */
        Object compiler = javax.tools.ToolProvider.getSystemJavaCompiler();
        System.out.println("   System Java compiler available : " + (compiler != null));
        System.out.println("   (true  = running on a full JDK)");
        System.out.println("   (false = running on a JRE only, which can still RUN this)");

        System.out.println("\n  THE FIVE EXECUTION PHASES");
        System.out.println("  ---------------------------------------------------------");
        System.out.println("   1. EDIT    TellerApp.java written  ......... (developer + JDK)");
        System.out.println("   2. COMPILE javac -> TellerApp.class ........ (JDK: javac)");
        System.out.println("   3. LOAD    ClassLoader reads the bytecode .. (JVM subsystem)");
        System.out.println("   4. VERIFY  Bytecode Verifier checks safety . (JVM subsystem)");
        System.out.println("   5. EXECUTE Interpreter + JIT run it ........ (JVM engine)");

        System.out.println("\n  PHASE 3 OBSERVED: THE CLASSLOADER DELEGATION CHAIN");
        System.out.println("  ---------------------------------------------------------");
        ClassLoader appLoader = PlatformInspector.class.getClassLoader();
        System.out.println("   This class was loaded by : " + appLoader);
        System.out.println("   Its parent               : " + appLoader.getParent());
        System.out.println("   String.class loaded by   : " + String.class.getClassLoader()
                           + "   <- null means the Bootstrap loader");
        System.out.println();
        System.out.println("   Delegation order: Bootstrap -> Platform -> Application.");
        System.out.println("   A child asks its parent FIRST, which is why no user class");
        System.out.println("   can impersonate java.lang.String.");

        System.out.println("\n  PHASE 5 OBSERVED: INTERPRETER AND JIT");
        System.out.println("  ---------------------------------------------------------");
        long start = System.nanoTime();
        double total = 0.0;
        for (int i = 0; i < 20_000_000; i++) {
            total += i * 0.18;            // simulates repeated VAT arithmetic
        }
        long elapsed = (System.nanoTime() - start) / 1_000_000;
        System.out.printf("   20,000,000 VAT operations in %d ms%n", elapsed);
        System.out.printf("   Accumulated total: %.2f%n", total);
        System.out.println("   A hot loop like this is detected and compiled to native");
        System.out.println("   code by the JIT, so it does not stay interpreted.");

        System.out.println("\n============================================================\n");
    }
}
