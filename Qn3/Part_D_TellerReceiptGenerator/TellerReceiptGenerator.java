/* ============================================================================
 * Qn.3 (d) - TellerReceiptGenerator                               (12 marks)
 * ----------------------------------------------------------------------------
 * Kampala FinTech cross-platform Java command-line teller terminal.
 *
 * REQUIREMENTS SATISFIED
 *   (i)   Prompts for and reads: customer full name (String), item description
 *         (String), unit price (double) and quantity (int)  -- java.util.Scanner
 *   (ii)  Computes Subtotal, 18% VAT and Grand Total
 *   (iii) Prints a neatly aligned console receipt, two decimal places,
 *         UGX currency labels                                -- System.out.printf()
 *
 * ESCAPE SEQUENCES USED
 *   \n  newline      - separates sections and ends every printf line
 *   \t  horizontal tab - indents the itemised line and the totals block
 *   \"  escaped quote - wraps the item description in the confirmation line
 * ========================================================================== */

import java.util.Scanner;

public class TellerReceiptGenerator {

    /* VAT is a policy constant: declared once, never reassigned. */
    private static final double VAT_RATE     = 0.18;
    private static final String CURRENCY     = "UGX";
    private static final int    RECEIPT_WIDTH = 52;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /* ---------------- (i) PROMPT FOR AND READ THE INPUTS ---------------- */

        System.out.print("\n========================================\n");
        System.out.print("   KAMPALA FINTECH - TELLER TERMINAL\n");
        System.out.print("========================================\n\n");

        System.out.print("Enter customer full name\t: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter item description\t\t: ");
        String itemDescription = scanner.nextLine();

        System.out.print("Enter unit price (UGX)\t\t: ");
        double unitPrice = scanner.nextDouble();

        System.out.print("Enter quantity\t\t\t: ");
        int quantity = scanner.nextInt();

        /* ---------------- (ii) COMPUTE THE BILLING FIGURES ---------------- */

        double subtotal   = unitPrice * quantity;
        double vatAmount  = subtotal * VAT_RATE;
        double grandTotal = subtotal + vatAmount;

        /* ---------------- (iii) PRINT THE ALIGNED RECEIPT ---------------- */

        System.out.printf("%n%s%n", "=".repeat(RECEIPT_WIDTH));
        System.out.printf("%s%n", centre("KAMPALA FINTECH (U) LTD"));
        System.out.printf("%s%n", centre("OFFICIAL CUSTOMER RECEIPT"));
        System.out.printf("%s%n", "=".repeat(RECEIPT_WIDTH));

        System.out.printf("Customer\t: %s%n", customerName);
        System.out.printf("Item\t\t: \"%s\"%n", itemDescription);

        System.out.printf("%s%n", "-".repeat(RECEIPT_WIDTH));
        System.out.printf("%-20s %5s %12s %12s%n", "DESCRIPTION", "QTY", "UNIT PRICE", "AMOUNT");
        System.out.printf("%s%n", "-".repeat(RECEIPT_WIDTH));

        System.out.printf("%-20.20s %5d %12.2f %12.2f%n",
                itemDescription, quantity, unitPrice, subtotal);

        System.out.printf("%s%n", "-".repeat(RECEIPT_WIDTH));

        System.out.printf("\t%-18s %s %,12.2f%n", "Subtotal",        CURRENCY, subtotal);
        System.out.printf("\t%-18s %s %,12.2f%n", "VAT @ 18%",       CURRENCY, vatAmount);
        System.out.printf("%s%n", "-".repeat(RECEIPT_WIDTH));
        System.out.printf("\t%-18s %s %,12.2f%n", "GRAND TOTAL",     CURRENCY, grandTotal);
        System.out.printf("%s%n", "=".repeat(RECEIPT_WIDTH));

        System.out.printf("%s%n", centre("Thank you for banking with us"));
        System.out.printf("%s%n", centre("Goods once sold are not returnable"));
        System.out.printf("%s%n%n", "=".repeat(RECEIPT_WIDTH));

        scanner.close();
    }

    /* Helper: centres a line within the receipt width. */
    private static String centre(String text) {
        if (text.length() >= RECEIPT_WIDTH) return text;
        int pad = (RECEIPT_WIDTH - text.length()) / 2;
        return " ".repeat(pad) + text;
    }
}
