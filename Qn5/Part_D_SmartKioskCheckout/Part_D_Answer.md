# Qn.5 (d) — SmartKioskCheckout (10 marks)

**Question:** Write a complete, compilable Java program named
`SmartKioskCheckout` using `Scanner` that:

- **i.** Displays a menu and uses a `switch`-case statement to select a package
  (1 = Data Bundle at UGX 5,000; 2 = Voice Combo at UGX 10,000;
  3 = Fiber Top-Up at UGX 25,000; `default` = invalid choice exit);
- **ii.** Prompts for student verification status (`boolean`) and wallet
  balance (`double`);
- **iii.** Uses a **nested if** to apply a 12% discount only if the user is a
  verified student **AND** the package price is >= UGX 10,000; and
- **iv.** Uses an `if...else` block to deduct the payable amount from the
  wallet balance or print an insufficient-funds warning.

---

## Files in this folder

Each roman numeral is delivered as a **strictly separate, independently
compilable and runnable file**, and the integrated program required by the
question is supplied alongside them.

Each roman numeral lives in **its own folder**, holding its own single source
file, its own verified output transcript and its own README. No unit shares a
directory with any other, and none of them reference each other.

```
Part_D_SmartKioskCheckout/
├── Part_D_Answer.md
├── i_PackageMenu/
│   ├── Step_i_PackageMenu.java
│   ├── Output_i.txt
│   └── README.md
├── ii_StudentVerification/
│   ├── Step_ii_StudentVerification.java
│   ├── Output_ii.txt
│   └── README.md
├── iii_NestedIfDiscount/
│   ├── Step_iii_NestedIfDiscount.java
│   ├── Output_iii.txt
│   └── README.md
├── iv_WalletDeduction/
│   ├── Step_iv_WalletDeduction.java
│   ├── Output_iv.txt
│   └── README.md
└── Full_Integrated_Program/
    ├── SmartKioskCheckout.java
    ├── Output_SmartKioskCheckout.txt
    └── README.md
```

| Roman numeral | Folder | Single source file | Main class |
|---|---|---|---|
| (i)   | `i_PackageMenu/` | `Step_i_PackageMenu.java` | `Step_i_PackageMenu` |
| (ii)  | `ii_StudentVerification/` | `Step_ii_StudentVerification.java` | `Step_ii_StudentVerification` |
| (iii) | `iii_NestedIfDiscount/` | `Step_iii_NestedIfDiscount.java` | `Step_iii_NestedIfDiscount` |
| (iv)  | `iv_WalletDeduction/` | `Step_iv_WalletDeduction.java` | `Step_iv_WalletDeduction` |
| —     | `Full_Integrated_Program/` | `SmartKioskCheckout.java` | `SmartKioskCheckout` |

```sh
cd i_PackageMenu          && javac Step_i_PackageMenu.java          && java Step_i_PackageMenu
cd ii_StudentVerification && javac Step_ii_StudentVerification.java && java Step_ii_StudentVerification
cd iii_NestedIfDiscount   && javac Step_iii_NestedIfDiscount.java   && java Step_iii_NestedIfDiscount
cd iv_WalletDeduction     && javac Step_iv_WalletDeduction.java     && java Step_iv_WalletDeduction
cd Full_Integrated_Program && javac SmartKioskCheckout.java         && java SmartKioskCheckout
```

---

## i. Menu and `switch`-case package selection

The three tariffs are held as `static final int` constants rather than as
literals inside the `switch`, so a price change touches one line only.

```java
switch (choice) {
    case 1: packageName = "Data Bundle";  packagePrice = PRICE_DATA_BUNDLE;  break;
    case 2: packageName = "Voice Combo";  packagePrice = PRICE_VOICE_COMBO;  break;
    case 3: packageName = "Fiber Top-Up"; packagePrice = PRICE_FIBER_TOPUP;  break;
    default:
        System.out.println("!! INVALID CHOICE: " + choice);
        input.close();
        return;                       // the invalid-choice exit
}
```

Two details carry the marks:

- **`break`** terminates each case. Without it Java *falls through* into the
  following case, so selecting `1` would overwrite the Data Bundle with the
  Voice Combo and then with the Fiber Top-Up — the customer would be charged
  UGX 25,000 for a UGX 5,000 bundle.
- **`default`** is the mandatory catch-all. A `switch` with no `default`
  silently does nothing for `0`, `9` or `-4`, leaving `packagePrice`
  definitely-unassigned and the kiosk in an undefined state. Here it prints the
  rejection and `return`s, which exits `main` cleanly.

## ii. Capturing verification status and wallet balance

```java
System.out.print("Are you a VERIFIED student? (true/false): ");
boolean isVerifiedStudent = input.nextBoolean();

System.out.print("Enter your wallet balance (UGX): ");
double walletBalance = input.nextDouble();
```

`nextBoolean()` accepts only the literals `true`/`false` in any letter case, so
a verification flag cannot be poisoned with a numeric or textual value.
`nextDouble()` matches the specification's `double` wallet balance, which may
legitimately carry cents.

## iii. The nested `if` discount rule

```java
if (isVerifiedStudent) {                            // OUTER: identity test
    if (packagePrice >= DISCOUNT_THRESHOLD) {       // INNER: tariff-band test
        discount = Math.round(packagePrice * (long) DISCOUNT_PERCENT / 100.0);
        payable  = packagePrice - discount;
    } else {
        // verified, but package below UGX 10,000 -> no discount
    }
} else {
    // unverified -> no discount
}
```

A genuine **nested** `if` is used rather than a single
`isVerifiedStudent && packagePrice >= 10000`, because the two conditions fail
for different business reasons and each needs its own message: "you are not
verified" is a different customer problem from "this package does not
qualify". The outer test also short-circuits the whole discount engine for
unverified users.

**Precision loss prevention.** The percentage is taken on exact whole
shillings (`price * 12 / 100.0`) and rounded exactly once with `Math.round`,
instead of chaining `price * 0.12` through repeated floating-point steps.
Binary `double` cannot represent `0.12` exactly, so accumulating such a factor
is precisely what produces the classic `0.1 + 0.2 == 0.30000000000000004`
drift in tariff engines. Computing on integers and rounding once keeps the
charged amount exact to the shilling.

## iv. The `if...else` debit

```java
if (walletBalance >= payable) {
    walletBalance = walletBalance - payable;     // debit happens once
    System.out.println("*** PAYMENT SUCCESSFUL ***");
} else {
    System.out.printf("Shortfall: UGX %.2f%n", payable - walletBalance);
    System.out.println("No amount was deducted.");
}
```

`if...else` is the correct construct because there are exactly two mutually
exclusive outcomes. The balance is compared **once** and mutated **once**, and
the failure branch performs no deduction at all — an account must never be
partially debited on a path that also reports failure.

---

## Verified sample runs

### Run 1 — verified student, Fiber Top-Up, sufficient funds

```
Select a package (1-3): 3
Selected: Fiber Top-Up  (UGX 25000)

Are you a VERIFIED student? (true/false): true
Enter your wallet balance (UGX): 48000.75

>> Verified student on a qualifying package: 12% loyalty discount applied.

------------- CHECKOUT SUMMARY -------------
Package          : Fiber Top-Up
Listed price     : UGX 25000.00
Student discount : UGX 3000.00
Amount payable   : UGX 22000.00
Wallet balance   : UGX 48000.75
--------------------------------------------
*** PAYMENT SUCCESSFUL ***
Debited          : UGX 22000.00
New balance      : UGX 26000.75
Fiber Top-Up has been activated. Thank you.
```

### Run 2 — verified student, Data Bundle (below threshold), underfunded

```
Select a package (1-3): 1
Selected: Data Bundle  (UGX 5000)

Are you a VERIFIED student? (true/false): true
Enter your wallet balance (UGX): 4000

>> Verified student, but package is below UGX 10000: no discount.

------------- CHECKOUT SUMMARY -------------
Package          : Data Bundle
Listed price     : UGX 5000.00
Student discount : UGX 0.00
Amount payable   : UGX 5000.00
Wallet balance   : UGX 4000.00
--------------------------------------------
!!! INSUFFICIENT FUNDS !!!
Shortfall        : UGX 1000.00
No amount was deducted. Please top up and retry.
```

### Run 3 — invalid menu choice

```
Select a package (1-3): 7

!! INVALID CHOICE: 7
!! Exiting kiosk session.
```

---

## Discount decision table

| Package | Price | Verified? | Discount | Payable |
|---------|------:|-----------|---------:|--------:|
| Data Bundle  |  5,000 | true  | 0 (below threshold) |  5,000 |
| Data Bundle  |  5,000 | false | 0 |  5,000 |
| Voice Combo  | 10,000 | true  | 1,200 |  8,800 |
| Voice Combo  | 10,000 | false | 0 | 10,000 |
| Fiber Top-Up | 25,000 | true  | 3,000 | 22,000 |
| Fiber Top-Up | 25,000 | false | 0 | 25,000 |

All five files were compiled with `javac` and executed; the transcripts above
are the real program output, not hand-written mock-ups.
