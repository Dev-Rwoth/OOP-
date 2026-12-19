/* ============================================================================
 *  Qn.5 (d) (i)  —  STRICTLY SEPARATE FILE  —  Step_i_PackageMenu.java
 * ----------------------------------------------------------------------------
 *  REQUIREMENT (i):
 *      "Displays a menu and uses a switch-case statement to select a package
 *       (1 = Data Bundle at UGX 5,000; 2 = Voice Combo at UGX 10,000;
 *        3 = Fiber Top-Up at UGX 25,000; default = invalid choice exit)."
 *
 *  This file solves requirement (i) ONLY. It compiles and runs on its own:
 *      javac Step_i_PackageMenu.java
 *      java  Step_i_PackageMenu
 * ==========================================================================*/

import java.util.Scanner;

public class Step_i_PackageMenu {

    /* Tariffs held as named constants — never as "magic numbers" buried in
       the switch. UGX is a zero-decimal currency, so whole-shilling prices are
       stored as int; no fractional shilling can therefore be lost here. */
    static final int PRICE_DATA_BUNDLE = 5000;
    static final int PRICE_VOICE_COMBO = 10000;
    static final int PRICE_FIBER_TOPUP = 25000;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        /* ---------------- The USSD-style menu ---------------- */
        System.out.println("===========================================");
        System.out.println("   CAMPUS SMART-CANTEEN / MOBILE-MONEY KIOSK");
        System.out.println("            PACKAGE SELECTION MENU");
        System.out.println("===========================================");
        System.out.println("  1. Data Bundle ............ UGX  5,000");
        System.out.println("  2. Voice Combo ............ UGX 10,000");
        System.out.println("  3. Fiber Top-Up ........... UGX 25,000");
        System.out.println("-------------------------------------------");
        System.out.print("Enter your choice (1-3): ");

        int choice = input.nextInt();

        String packageName;
        int    packagePrice;

        /* ---------------- The switch-case selector ----------------
           Every case ends in `break` so that control leaves the switch
           instead of falling through into the next (cheaper/dearer) tariff.
           `default` is the mandatory catch-all for any value outside 1-3. */
        switch (choice) {

            case 1:
                packageName  = "Data Bundle";
                packagePrice = PRICE_DATA_BUNDLE;
                break;

            case 2:
                packageName  = "Voice Combo";
                packagePrice = PRICE_VOICE_COMBO;
                break;

            case 3:
                packageName  = "Fiber Top-Up";
                packagePrice = PRICE_FIBER_TOPUP;
                break;

            default:
                System.out.println();
                System.out.println("!! INVALID CHOICE: " + choice);
                System.out.println("!! Session terminated. Please dial again.");
                input.close();
                return;                       // <-- the "invalid choice exit"
        }

        System.out.println();
        System.out.println("Package selected : " + packageName);
        System.out.println("Listed price     : UGX " + packagePrice);

        input.close();
    }
}
