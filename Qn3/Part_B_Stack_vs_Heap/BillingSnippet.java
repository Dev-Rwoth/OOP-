/* ============================================================================
 * Qn.3 (b) - THE REQUIRED EXECUTABLE SNIPPET
 * ----------------------------------------------------------------------------
 * Declares int qty = 4, double unitPrice = 12500.50, boolean isTaxable = true
 * and String item = "Router", computes the total cost, and prints the Stack
 * versus Heap allocation diagram for these exact bindings.
 * ========================================================================== */

public class BillingSnippet {

    public static void main(String[] args) {

        /* ---------------- THE FOUR REQUIRED DECLARATIONS ---------------- */
        int     qty       = 4;
        double  unitPrice = 12500.50;
        boolean isTaxable = true;
        String  item      = "Router";

        /* ---------------- COMPUTE THE TOTAL COST ---------------- */
        double subtotal = qty * unitPrice;                 // 4 * 12500.50
        double vat      = isTaxable ? subtotal * 0.18 : 0.0;
        double total    = subtotal + vat;

        /* ---------------- OUTPUT ---------------- */
        System.out.println("\n=========== KAMPALA FINTECH - LINE ITEM ===========\n");
        System.out.printf("  Item        : %s%n",             item);
        System.out.printf("  Quantity    : %d%n",             qty);
        System.out.printf("  Unit Price  : UGX %,.2f%n",      unitPrice);
        System.out.printf("  Taxable     : %b%n",             isTaxable);
        System.out.println("  " + "-".repeat(44));
        System.out.printf("  Subtotal    : UGX %,.2f%n",      subtotal);
        System.out.printf("  VAT (18%%)   : UGX %,.2f%n",     vat);
        System.out.printf("  TOTAL COST  : UGX %,.2f%n",      total);

        /* ---------------- MEMORY ALLOCATION DIAGRAM ---------------- */
        System.out.println("\n\n====== STACK vs HEAP MEMORY ALLOCATION DIAGRAM ======\n");

        System.out.println("        STACK (thread-private)                    HEAP (shared)");
        System.out.println("   +----------------------------------+     +--------------------------+");
        System.out.println("   |      main() STACK FRAME          |     |   String Constant Pool   |");
        System.out.println("   +----------------------------------+     |                          |");
        System.out.printf ("   | qty       | int     | %-10d |     |   +------------------+   |%n", qty);
        System.out.println("   |           | 4 bytes | VALUE      |     |   |    \"Router\"     |<--+--+");
        System.out.println("   +----------------------------------+     |   |  (interned)      |   |  |");
        System.out.printf ("   | unitPrice | double  | %-10.2f |     |   +------------------+   |  |%n", unitPrice);
        System.out.println("   |           | 8 bytes | VALUE      |     |                          |  |");
        System.out.println("   +----------------------------------+     |   +------------------+   |  |");
        System.out.printf ("   | isTaxable | boolean | %-10b |     |   | String[0] (args) |<--+-+|%n", isTaxable);
        System.out.println("   |           | 1 byte  | VALUE      |     |   +------------------+   | ||");
        System.out.println("   +----------------------------------+     +--------------------------+ ||");
        System.out.println("   | item      | ref     | 0x1A2B3C   |------------------------------------+|");
        System.out.println("   |           | ADDRESS ONLY         |                                     |");
        System.out.println("   +----------------------------------+                                     |");
        System.out.println("   | args      | ref     | 0x7F8E9D   |-------------------------------------+");
        System.out.println("   +----------------------------------+");
        System.out.printf ("   | subtotal  | double  | %-10.2f |   <- computed%n", subtotal);
        System.out.printf ("   | vat       | double  | %-10.2f |   <- computed%n", vat);
        System.out.printf ("   | total     | double  | %-10.2f |   <- computed%n", total);
        System.out.println("   +----------------------------------+");

        System.out.println("\n   KEY POINTS");
        System.out.println("   ---------------------------------------------------------");
        System.out.println("   1. qty, unitPrice, isTaxable are PRIMITIVES. Their actual");
        System.out.println("      VALUES sit directly in the main() stack frame.");
        System.out.println("   2. item is a REFERENCE variable. The stack holds only the");
        System.out.println("      4/8-byte address; the \"Router\" character data lives on");
        System.out.println("      the heap, in the String Constant Pool because it is a");
        System.out.println("      compile-time literal.");
        System.out.println("   3. The stack frame is destroyed the instant main() returns.");
        System.out.println("      Heap objects persist until the Garbage Collector proves");
        System.out.println("      they are unreachable.");
        System.out.println("   4. The stack is private to the thread; the heap is shared");
        System.out.println("      by every thread in the teller terminal.");

        System.out.println("\n   PROOF THAT LITERALS ARE INTERNED (one heap object, two refs)");
        System.out.println("   ---------------------------------------------------------");
        String item2 = "Router";              // same literal
        String item3 = new String("Router");  // forced NEW heap object

        System.out.println("   item  == item2            : " + (item == item2)
                           + "    (same pooled object)");
        System.out.println("   item  == item3            : " + (item == item3)
                           + "   (new String = different object)");
        System.out.println("   item.equals(item3)        : " + item.equals(item3)
                           + "    (same CONTENTS)");
        System.out.println();
    }
}
