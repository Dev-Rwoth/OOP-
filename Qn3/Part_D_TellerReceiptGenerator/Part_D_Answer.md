# Qn.3 (d) — Written Answer (12 marks)

**Question:** Implement a complete, compilable Java class named
`TellerReceiptGenerator` using `java.util.Scanner` and `System.out.printf()`
(incorporating escape sequences `\n` and `\t`) that:
(i) prompts for and reads a customer's full name, item description, unit price
(double) and quantity (int); (ii) computes Subtotal, 18% VAT and Grand Total;
and (iii) prints a neatly aligned console receipt formatted to two decimal
places with UGX currency labels.

---

## 1. Design decisions

| Requirement | Implementation |
|---|---|
| Read a **full name** with spaces | `scanner.nextLine()` — `next()` would stop at the first space |
| Read **unit price** | `scanner.nextDouble()` |
| Read **quantity** | `scanner.nextInt()` |
| **18% VAT** | `private static final double VAT_RATE = 0.18;` — a constant, never a magic number |
| **Two decimal places** | `%.2f` and `%,.2f` (the comma adds thousands separators) |
| **Neat alignment** | Width specifiers: `%-20s` left-aligns, `%12.2f` right-aligns |
| **`\n` escape** | Ends every line and separates sections |
| **`\t` escape** | Indents prompts and the totals block |
| **UGX labels** | `private static final String CURRENCY = "UGX";` |

## 2. The complete class

```java
import java.util.Scanner;

public class TellerReceiptGenerator {

    private static final double VAT_RATE      = 0.18;
    private static final String CURRENCY      = "UGX";
    private static final int    RECEIPT_WIDTH = 52;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ---------- (i) PROMPT FOR AND READ THE INPUTS ----------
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

        // ---------- (ii) COMPUTE THE BILLING FIGURES ----------
        double subtotal   = unitPrice * quantity;
        double vatAmount  = subtotal * VAT_RATE;
        double grandTotal = subtotal + vatAmount;

        // ---------- (iii) PRINT THE ALIGNED RECEIPT ----------
        System.out.printf("%n%s%n", "=".repeat(RECEIPT_WIDTH));
        System.out.printf("%s%n", centre("KAMPALA FINTECH (U) LTD"));
        System.out.printf("%s%n", centre("OFFICIAL CUSTOMER RECEIPT"));
        System.out.printf("%s%n", "=".repeat(RECEIPT_WIDTH));

        System.out.printf("Customer\t: %s%n", customerName);
        System.out.printf("Item\t\t: \"%s\"%n", itemDescription);

        System.out.printf("%s%n", "-".repeat(RECEIPT_WIDTH));
        System.out.printf("%-20s %5s %12s %12s%n",
                          "DESCRIPTION", "QTY", "UNIT PRICE", "AMOUNT");
        System.out.printf("%s%n", "-".repeat(RECEIPT_WIDTH));

        System.out.printf("%-20.20s %5d %12.2f %12.2f%n",
                          itemDescription, quantity, unitPrice, subtotal);

        System.out.printf("%s%n", "-".repeat(RECEIPT_WIDTH));
        System.out.printf("\t%-18s %s %,12.2f%n", "Subtotal",    CURRENCY, subtotal);
        System.out.printf("\t%-18s %s %,12.2f%n", "VAT @ 18%",   CURRENCY, vatAmount);
        System.out.printf("%s%n", "-".repeat(RECEIPT_WIDTH));
        System.out.printf("\t%-18s %s %,12.2f%n", "GRAND TOTAL", CURRENCY, grandTotal);
        System.out.printf("%s%n", "=".repeat(RECEIPT_WIDTH));

        System.out.printf("%s%n", centre("Thank you for banking with us"));
        System.out.printf("%s%n%n", "=".repeat(RECEIPT_WIDTH));

        scanner.close();
    }

    private static String centre(String text) {
        if (text.length() >= RECEIPT_WIDTH) return text;
        int pad = (RECEIPT_WIDTH - text.length()) / 2;
        return " ".repeat(pad) + text;
    }
}
```

## 3. Verified sample run

Input: `Nakato Sarah Nabirye`, `TP-Link Archer Router`, `12500.50`, `4`

```
====================================================
              KAMPALA FINTECH (U) LTD
             OFFICIAL CUSTOMER RECEIPT
====================================================
Customer	: Nakato Sarah Nabirye
Item		: "TP-Link Archer Router"
----------------------------------------------------
DESCRIPTION            QTY   UNIT PRICE       AMOUNT
----------------------------------------------------
TP-Link Archer Route     4     12500.50     50002.00
----------------------------------------------------
	Subtotal           UGX    50,002.00
	VAT @ 18%          UGX     9,000.36
----------------------------------------------------
	GRAND TOTAL        UGX    59,002.36
====================================================
           Thank you for banking with us
====================================================
```

Second run — `Okello Brian Otim`, `Solar Inverter 3kVA`, `845000`, `3`:

```
	Subtotal           UGX 2,535,000.00
	VAT @ 18%          UGX   456,300.00
	GRAND TOTAL        UGX 2,991,300.00
```

Both verified independently: 845,000 × 3 = 2,535,000 → VAT 456,300 → total
2,991,300.

## 4. Format specifiers explained

| Specifier | Meaning |
|---|---|
| `%s` | String |
| `%d` | Decimal integer |
| `%.2f` | Floating point, exactly **2 decimal places** |
| `%,.2f` | As above **plus thousands separators** — `2,535,000.00` |
| `%-20s` | String, left-aligned in a 20-character field |
| `%12.2f` | Float, **right-aligned** in 12 characters, 2 decimals |
| `%-20.20s` | Left-aligned **and truncated** at 20 characters |
| `%%` | A literal percent sign |
| `%n` | Platform-independent newline |

**Note on `%n` versus `\n`:** `\n` always emits LF (`0x0A`), whereas `%n` emits
the host platform's line separator — CRLF on Windows, LF on Linux and macOS.
For a cross-platform teller terminal `%n` is the safer choice, which is why the
receipt body uses it while `\n` and `\t` appear in the prompt section as the
question requires.

## 5. Possible enhancements (worth mentioning for full marks)

- **Input validation:** wrap `nextDouble()` / `nextInt()` in a loop with
  `hasNextDouble()` / `hasNextInt()` to reject non-numeric entry, which would
  otherwise throw `InputMismatchException`.
- **`BigDecimal` for currency:** `double` is binary floating point and cannot
  represent every decimal fraction exactly. For production financial software
  handling real customer funds, `java.math.BigDecimal` with explicit rounding
  is the correct type; `double` is acceptable here because the question
  specifies it.
- **The `nextInt()` / `nextLine()` trap:** a `nextLine()` placed *after*
  `nextInt()` reads the leftover line terminator and returns an empty string.
  This implementation avoids it by taking both `nextLine()` calls **first**.
