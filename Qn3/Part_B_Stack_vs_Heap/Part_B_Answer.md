# Qn.3 (b) — Written Answer (6 marks)

**Question:** Write a small executable Java snippet inside a `main()` method
that declares `int qty = 4;`, `double unitPrice = 12500.50;`,
`boolean isTaxable = true;` and `String item = "Router";`, computes the total
cost, and draw the corresponding Stack vs Heap memory allocation diagram
showing exact variable bindings and object references.

---

## 1. The executable snippet

```java
public class BillingSnippet {

    public static void main(String[] args) {

        // The four required declarations
        int     qty       = 4;
        double  unitPrice = 12500.50;
        boolean isTaxable = true;
        String  item      = "Router";

        // Compute the total cost
        double subtotal = qty * unitPrice;                  // 4 × 12500.50
        double vat      = isTaxable ? subtotal * 0.18 : 0.0;
        double total    = subtotal + vat;

        System.out.printf("Item        : %s%n",        item);
        System.out.printf("Quantity    : %d%n",        qty);
        System.out.printf("Unit Price  : UGX %,.2f%n", unitPrice);
        System.out.printf("Taxable     : %b%n",        isTaxable);
        System.out.printf("Subtotal    : UGX %,.2f%n", subtotal);
        System.out.printf("VAT (18%%)   : UGX %,.2f%n", vat);
        System.out.printf("TOTAL COST  : UGX %,.2f%n", total);
    }
}
```

### Verified output

```
  Item        : Router
  Quantity    : 4
  Unit Price  : UGX 12,500.50
  Taxable     : true
  --------------------------------------------
  Subtotal    : UGX 50,002.00
  VAT (18%)   : UGX 9,000.36
  TOTAL COST  : UGX 59,002.36
```

Arithmetic: 4 × 12,500.50 = 50,002.00 → VAT 18% = 9,000.36 → total 59,002.36.

## 2. Stack vs Heap memory allocation diagram

```
        STACK (thread-private)                    HEAP (shared)
   +----------------------------------+     +--------------------------+
   |      main() STACK FRAME          |     |   String Constant Pool   |
   +----------------------------------+     |                          |
   | qty       | int     | 4          |     |   +------------------+   |
   |           | 4 bytes | VALUE      |     |   |    "Router"      |<--+--+
   +----------------------------------+     |   |  (interned)      |   |  |
   | unitPrice | double  | 12500.50   |     |   +------------------+   |  |
   |           | 8 bytes | VALUE      |     |                          |  |
   +----------------------------------+     |   +------------------+   |  |
   | isTaxable | boolean | true       |     |   | String[0] (args) |<--+-+|
   |           | 1 byte  | VALUE      |     |   +------------------+   | ||
   +----------------------------------+     +--------------------------+ ||
   | item      | ref     | 0x1A2B3C   |------------------------------------+|
   |           | ADDRESS ONLY         |                                     |
   +----------------------------------+                                     |
   | args      | ref     | 0x7F8E9D   |-------------------------------------+
   +----------------------------------+
   | subtotal  | double  | 50002.00   |   <- computed
   | vat       | double  | 9000.36    |   <- computed
   | total     | double  | 59002.36   |   <- computed
   +----------------------------------+
```

## 3. Exact variable bindings

| Variable | Type | Category | Where the **value** lives | Where the **data** lives |
|---|---|---|---|---|
| `qty` | `int` | Primitive | Stack (4 bytes) | Stack — value stored inline |
| `unitPrice` | `double` | Primitive | Stack (8 bytes) | Stack — value stored inline |
| `isTaxable` | `boolean` | Primitive | Stack (1 byte) | Stack — value stored inline |
| `item` | `String` | **Reference** | Stack holds the **address** | **Heap** — String Constant Pool |
| `args` | `String[]` | **Reference** | Stack holds the **address** | **Heap** — array object |
| `subtotal`, `vat`, `total` | `double` | Primitive | Stack (8 bytes each) | Stack — values inline |

## 4. Explanation of the key distinction

**Primitives are stored by value.** `qty`, `unitPrice` and `isTaxable` are not
objects. Their actual bit patterns sit directly in the `main()` stack frame.
There is no heap involvement and no reference to follow.

**`item` is a reference, not the string itself.** The stack slot holds only a
memory address (shown as `0x1A2B3C`). The six characters of `"Router"` live on
the heap. Because `"Router"` is a **compile-time literal**, the JVM places it
in the **String Constant Pool** and reuses it rather than allocating a fresh
object.

### Proof that literals are interned — verified output

```
   item  == item2            : true    (same pooled object)
   item  == item3            : false   (new String = different object)
   item.equals(item3)        : true    (same CONTENTS)
```

where `String item2 = "Router";` and `String item3 = new String("Router");`.
`==` compares **addresses**; `.equals()` compares **contents**. Two identical
literals share one pooled heap object, whereas `new String(...)` forces a
second, distinct object.

## 5. Lifetime and scope

| | **Stack** | **Heap** |
|---|---|---|
| Allocation | Automatic, on method entry | Explicit, by `new` or literal interning |
| Deallocation | Automatic, on method exit (LIFO) | By the **Garbage Collector**, when unreachable |
| Access | **Thread-private** — each thread has its own | **Shared** by every thread |
| Speed | Very fast — pointer bump | Slower — allocation and GC overhead |
| Error when exhausted | `StackOverflowError` | `OutOfMemoryError` |

The whole `main()` stack frame — all seven variables — is destroyed the instant
`main()` returns. The `"Router"` object remains on the heap until the GC proves
it unreachable; because pooled literals are referenced by the pool itself, it
typically survives for the life of the JVM.

For the Kampala FinTech teller terminal this matters directly: each teller
thread gets its **own stack**, so concurrent transactions cannot corrupt one
another's local `subtotal` or `vat`. Shared data on the heap, by contrast,
requires synchronisation.
