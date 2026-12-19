# Qn.5 (c) — Three Bugs in the Kiosk Validation Snippet (7 marks)

**Question:** The kiosk validation snippet contains three critical logical and
syntax bugs that corrupt student discount and balance checks. Identify each bug
and write the refactored, bug-free Java method.

```java
public static void checkPromo(int score, String tier, double balance) {
    if (score >= 50) {
        System.out.println("Pass");
    } else if (score >= 80) {
        System.out.println("Distinction");
    }
    if (tier == "GOLD" && balance = 5000) {
        System.out.println("VIP Discount Unlocked");
    }
}
```

Three **independent, separately runnable files** accompany this answer:

| Unit | File | Purpose |
|---|---|---|
| 1 | `CheckPromoBroken.java.BROKEN` | the snippet verbatim; proves the real `javac` error |
| 2 | `CheckPromoFixed.java` | the refactored, bug-free method + proof harness |
| 3 | `BugProof_ReferenceVsEquals.java` | isolated run-time proof of bugs 1 and 2 |

---

## BUG 1 — Unreachable ladder rung: the bands are tested in the wrong order

**Type:** Logical error (the code compiles and runs, and is silently wrong).

An `if...else if` ladder is evaluated **top-down and stops at the first true
rung**. `score >= 50` is the *wider* band and it is tested first, so it
swallows every score of 80 and above. The `score >= 80` rung can therefore
**never** execute — it is dead code. A student scoring 95 is told `Pass`
instead of `Distinction`.

A second defect sits in the same ladder: there is no trailing `else`, so a
score below 50 produces **no output at all** and the caller cannot distinguish
"failed" from "not evaluated".

**Proof** (from `BugProof_ReferenceVsEquals.java`):

```
-- BROKEN order (>= 50 tested first) --
  score 95:
    output: Pass
  score 80:
    output: Pass
  score 79:
    output: Pass
  score 50:
    output: Pass
  score 49:
            <- nothing printed
```

**Fix:** test the narrowest / highest band first and add a catch-all `else`.

```java
if (score >= 80)      { System.out.println("Distinction"); }
else if (score >= 50) { System.out.println("Pass"); }
else                  { System.out.println("Fail"); }
```

## BUG 2 — `tier == "GOLD"` compares references, not characters

**Type:** Logical error (compiles, runs, silently wrong).

`String` is an object, so `==` asks *"are these the same object in memory?"*,
not *"do these hold the same characters?"*. It appears to work only when both
sides are compile-time literals, because the compiler interns those in the
string pool. A `tier` value that arrives from a `Scanner`, a database row, an
HTTP payload or a USSD gateway is constructed **at run time** and is a
different object, so a genuine GOLD customer is refused the discount.

**Proof** (same file):

```
literalTier == "GOLD"         -> true
runtimeTier == "GOLD"         -> false   <-- SAME TEXT, WRONG ANSWER
builtTier   == "GOLD"         -> false   <-- SAME TEXT, WRONG ANSWER

"GOLD".equals(literalTier)     -> true
"GOLD".equals(runtimeTier)     -> true
"GOLD".equals(builtTier)       -> true
"GOLD".equals(null)            -> false   (null-safe, no exception)
```

**Fix:** compare by value, with the literal as the receiver so a `null` tier
returns `false` instead of throwing `NullPointerException`:

```java
if ("GOLD".equals(tier) && ...)
```

## BUG 3 — `balance = 5000` assigns instead of comparing

**Type:** Syntax / compilation error (the program does not build at all).

`=` is the **assignment** operator; `==` and `>=` are the **comparison**
operators. `balance = 5000` overwrites the parameter with 5000 and yields a
`double`, but `&&` requires a `boolean` on both sides, so compilation fails.

> In C this bug would compile and the condition would be treated as "non-zero =
> true", silently destroying the caller's balance. Java's type system catches
> it — which is why the error message is a gift, not an obstacle.

**Actual compiler output:**

```
CheckPromoBroken.java:23: error: bad operand types for binary operator '&&'
        if (tier == "GOLD" && balance = 5000) {
                           ^
  first type:  boolean
  second type: double
1 error
```

**Fix:** the business rule is a *minimum* VIP balance, so the correct operator
is `>=`, not even `==`. An exact `== 5000.0` equality test on a `double` is
itself unsafe, because binary floating-point values that look equal on screen
often differ in their last bits:

```java
if ("GOLD".equals(tier) && balance >= VIP_BALANCE_THRESHOLD)
```

---

## The refactored, bug-free method

```java
public class CheckPromoFixed {

    static final double VIP_BALANCE_THRESHOLD = 5000.0;

    public static void checkPromo(int score, String tier, double balance) {

        // FIX 1: highest band first, plus a catch-all else
        if (score >= 80) {
            System.out.println("Distinction");
        } else if (score >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        // FIX 2: value comparison, null-safe   FIX 3: >= instead of =
        if ("GOLD".equals(tier) && balance >= VIP_BALANCE_THRESHOLD) {
            System.out.println("VIP Discount Unlocked");
        }
    }
}
```

### Summary of the three fixes

| # | Bug | Kind | Fix |
|---|---|---|---|
| 1 | `score >= 50` tested before `score >= 80`, making the Distinction rung unreachable (and no `else`) | Logical | Order the ladder highest band first; add a catch-all `else` |
| 2 | `tier == "GOLD"` compares object references | Logical | `"GOLD".equals(tier)` — value comparison, null-safe |
| 3 | `balance = 5000` assigns a `double` where `&&` needs a `boolean` | Syntax (won't compile) | `balance >= VIP_BALANCE_THRESHOLD` |

---

## Verified output of the fixed method

```
--- 92, GOLD, 7000.0  (was printing 'Pass') ---
Distinction
VIP Discount Unlocked

--- 85, GOLD, 5000.0  (exactly on the threshold) ---
Distinction
VIP Discount Unlocked

--- 64, GOLD, 9000.0 ---
Pass
VIP Discount Unlocked

--- 90, SILVER, 9000.0 ---
Distinction

--- 40, null, 9000.0  (null tier is safe) ---
Fail

--- 88, new String("GOLD"), 6000.0 ---
    runtimeTier == "GOLD"      -> false
    "GOLD".equals(runtimeTier) -> true
Distinction
VIP Discount Unlocked
```

The last case is decisive: with the original `tier == "GOLD"` a verified GOLD
customer whose tier string was built at run time was refused the VIP discount
even though the text matched exactly.
