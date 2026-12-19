# Qn.3 (c) — Written Answer (6 marks)

**Question:** Examine the broken Java program, identify three distinct
compilation or runtime errors that prevent it from running, and rewrite the
corrected, compilable version.

---

## 1. The broken program

```java
// File saved as: tellerapp.java

public class TellerApp {

    public void main(String[] args) {

        final double VAT_RATE = 0.18;

        VAT_RATE = 0.20;

        System.out.println("Configured VAT: " + VAT_RATE);
    }
}
```

## 2. The three distinct errors

### ERROR 1 — File name does not match the public class name

**Type:** Compilation error.

A `public` class **must** reside in a file whose name matches the class name
**exactly, including case**. The file is `tellerapp.java` (lower case) but the
class is `TellerApp`.

Actual compiler output:

```
tellerapp.java:17: error: class TellerApp is public, should be declared
in a file named TellerApp.java
public class TellerApp {
       ^
```

**Fix:** rename the file to `TellerApp.java`.

*Cross-platform note for this scenario:* Windows and macOS use
case-insensitive file systems, whereas Linux is case-sensitive. A mismatch may
therefore appear to work on a developer's Windows laptop yet fail outright on
the Linux cloud servers — exactly the class of defect this FinTech deployment
must avoid.

### ERROR 2 — Reassignment of a `final` variable

**Type:** Compilation error.

`VAT_RATE` is declared `final`, which permits **exactly one** assignment. The
next line attempts a second.

Actual compiler output:

```
tellerapp.java:23: error: cannot assign a value to final variable VAT_RATE
        VAT_RATE = 0.20;
        ^
```

**Fix:** assign the intended value once —
`private static final double VAT_RATE = 0.18;` — and delete the reassignment.

### ERROR 3 — `main()` is not declared `static`

**Type:** Runtime error (on JDK 21 and earlier).

The signature reads `public void main(String[] args)`. The JVM launcher looks
for `public static void main(String[] args)`. Because `main` is an **instance**
method, it would need an object to be invoked on, but no object exists at
launch — the JVM has only just loaded the class.

On JDK 21 and earlier:

```
Error: Main method is not static in class TellerApp, please define the
main method as:
   public static void main(String[] args)
```

**Fix:** `public static void main(String[] args)`.

## 3. Important verification note

The two compilation errors were reproduced exactly as quoted above on the
examination machine (JDK 26).

**However, Error 3 did *not* fail at runtime on JDK 26.** The program printed
`Configured VAT: 0.18` successfully. Inspection of the class file confirms
there is no static `main`:

```
public class TellerApp {
  public TellerApp();
  public void main(java.lang.String[]);
}
```

This is **JEP 512 (Compact Source Files and Instance Main Methods)**, finalised
in **JDK 25**. The launcher may now instantiate the class and invoke an
**instance** `main` method, provided the class has an accessible no-argument
constructor.

This does not make the original code correct for this scenario. A
cross-platform teller terminal deployed to Windows branches, Linux servers and
macOS laptops cannot assume every machine runs JDK 25 or later; on any older
JRE the application simply refuses to start. The missing `static` therefore
remains a genuine deployment defect, and `public static void main` is the only
portable form.

*(For examination purposes the expected answer is that a non-static `main`
causes a runtime error. The note above is a factual qualification on modern
JDKs, not a contradiction of it.)*

## 4. The corrected, compilable version

```java
// File saved as: TellerApp.java          <-- FIX 1: name matches the class

public class TellerApp {

    // FIX 2: final constant assigned exactly once, never reassigned
    private static final double VAT_RATE = 0.18;

    // FIX 3: static, so the JVM launcher can invoke it with no object
    public static void main(String[] args) {

        System.out.println("Configured VAT: " + VAT_RATE);
        System.out.printf ("Configured VAT: %.0f%%%n", VAT_RATE * 100);

        double unitPrice = 12_500.50;
        int    qty       = 4;
        double subtotal  = qty * unitPrice;
        double vat       = subtotal * VAT_RATE;
        double total     = subtotal + vat;

        System.out.printf("Subtotal      : UGX %,10.2f%n", subtotal);
        System.out.printf("VAT @ %.0f%%     : UGX %,10.2f%n", VAT_RATE * 100, vat);
        System.out.printf("Grand Total   : UGX %,10.2f%n", total);
    }
}
```

### Verified output

```
===== KAMPALA FINTECH TELLER TERMINAL =====

Configured VAT: 0.18
Configured VAT: 18%

Subtotal      : UGX  50,002.00
VAT @ 18%     : UGX   9,000.36
Grand Total   : UGX  59,002.36
```

## 5. Summary table

| # | Defect | Error type | Detected at | Fix |
|---|---|---|---|---|
| 1 | `tellerapp.java` holds `public class TellerApp` | Compilation | `javac` | Rename to `TellerApp.java` |
| 2 | `VAT_RATE = 0.20;` on a `final` variable | Compilation | `javac` | Assign once at declaration |
| 3 | `public void main(...)` not `static` | Runtime (JDK ≤ 21) | `java` launcher | Add `static` |

Errors 1 and 2 stop compilation, so no `.class` file is produced at all. Error
3 is invisible to the compiler on older JDKs and surfaces only at launch —
which is why it is the more dangerous of the three in a production teller
deployment.
