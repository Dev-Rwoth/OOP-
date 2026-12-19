# Qn.5 (a) — Selection Statements in Java (6 marks)

**Question:** Explain the operational differences and ideal selection criteria
among `if`, `if...else`, nested `if`, the `if...else if` ladder and
`switch`-case statements in Java, emphasizing why `break` and `default` are
critical in `switch` blocks.

Each construct is supplied as its own **independent, separately runnable
file**:

| Unit | File | Construct |
|---|---|---|
| 1 | `Demo_1_SimpleIf.java` | simple `if` |
| 2 | `Demo_2_IfElse.java` | `if...else` |
| 3 | `Demo_3_NestedIf.java` | nested `if` |
| 4 | `Demo_4_IfElseIfLadder.java` | `if...else if` ladder |
| 5 | `Demo_5_SwitchCase.java` | `switch`-case with `break` + `default` |
| 6 | `Demo_6_SwitchWithoutBreak.java` | proof of why `break`/`default` matter |

---

## 1. Comparison table

| Construct | How it operates | Number of outcomes | Ideal selection criterion | Kiosk example |
|---|---|---|---|---|
| `if` | Evaluates one boolean expression; runs the block only when true. | 1 (act or do nothing) | A single optional action — a guard or warning with no alternative. | Flag a wallet below the reserve floor. |
| `if...else` | One expression, two mutually exclusive blocks; exactly one always runs. | 2 | A genuine binary decision. | Debit the wallet **or** decline for insufficient funds. |
| Nested `if` | An `if` inside an `if`; the inner test is reached only after the outer passes. | Hierarchical | **Dependent** conditions where each failure level needs its own message. | Verified student (outer) **and** tariff ≥ UGX 10,000 (inner). |
| `if...else if` ladder | Conditions tested top-down; the first true rung wins, the rest are skipped; trailing `else` is the catch-all. | Many | **Ranges** and unrelated boolean expressions (`>=`, `<`, compound tests, method calls). | Map a loyalty score to a discount tier. |
| `switch`-case | The expression is evaluated **once** and matched against constant labels, typically through a jump table. | Many | One variable against many **discrete constants** — USSD codes, package ids. | Select package 1, 2 or 3. |

## 2. The operational difference that matters most

An `if...else if` ladder **re-evaluates a condition on every rung** until one
succeeds, so a match on the last rung costs every comparison above it. A
`switch` evaluates its expression **once** and jumps, so its cost does not grow
with the number of cases. That is why a USSD menu with twenty package codes
belongs in a `switch`, while a tariff-band test such as
`price >= 10000` can only be expressed as a ladder — `switch` compares for
**equality against constants** and cannot test a range at all.

**Type restriction:** `switch` accepts `byte`, `short`, `char`, `int`, their
wrapper classes, `String` and `enum`. It does **not** accept `double`,
`float`, `long` or `boolean`. A wallet balance (a `double`) therefore can never
be switched on — it must go through `if...else`.

**Nested `if` vs `&&`:** `if (a) { if (b) {...} }` and `if (a && b) {...}`
select the same success path, but the nested form preserves *why* a check
failed. Collapsing them into one `&&` throws that information away, which is
unacceptable at a payment kiosk where "you are not a verified student" and
"this package does not qualify for the discount" demand different messages.

## 3. Why `break` is critical

Java's `switch` uses **fall-through** semantics: a `case` label is an *entry
point*, not a self-contained block. Once control enters a case it keeps
executing straight through every following case until it meets a `break`,
a `return`, or the closing brace.

`Demo_6_SwitchWithoutBreak.java` proves the damage — real program output:

```
--- BROKEN switch (no break, no default) ---
Customer chose 1 but is charged: UGX 25000

--- CORRECT switch (break + default) ---
Customer chose 1 and is charged: UGX 5000
```

A customer who selected the UGX 5,000 Data Bundle is charged **UGX 25,000**,
because `case 1` fell through `case 2` into `case 3` and each assignment
overwrote the last. In a mobile-money kiosk that is a financial loss and a
regulatory incident, not a cosmetic bug.

(Deliberate fall-through is legitimate — grouping `case 1: case 2:` to share
one action — but it must be intentional and commented.)

## 4. Why `default` is critical

`default` is the catch-all executed when no `case` label matches. Without it a
`switch` given an out-of-range value **does nothing at all, silently**:

```
--- Missing default, invalid input 9 ---
Price after switch: -1  (silently unhandled - no branch ran)
```

Three consequences:

1. **Silent failure.** The program continues as though a valid selection was
   made. A USSD user who mistypes `9` gets no feedback.
2. **Definite-assignment errors.** If each case assigns a local variable, the
   compiler rejects any later use of it — *"variable packagePrice might not
   have been initialized"* — because no path guarantees assignment. `default`
   closes that hole.
3. **Corrupt state.** With a field or a pre-initialised variable there is no
   compiler error at all; the stale or sentinel value flows onward into the
   balance check. This is exactly how an invalid tariff reaches a real ledger.

**Rule applied throughout Question 5:** every `case` ends in `break` (or
`return`), and every `switch` carries a `default` that rejects the input
explicitly.

---

## Verified output of all six units

```
===== Demo_1_SimpleIf =====
Wallet balance: UGX 800.0
LOW BALANCE: please top up before checkout.
Kiosk ready.

===== Demo_2_IfElse =====
DECLINED. Shortfall: UGX 1000.00

===== Demo_3_NestedIf =====
Verified, but tariff below UGX 10,000 -> no discount.

===== Demo_4_IfElseIfLadder =====
Loyalty score 92  ->  PLATINUM  (15% off)
Loyalty score 71  ->  GOLD      (10% off)
Loyalty score 55  ->  SILVER     (5% off)
Loyalty score 20  ->  STANDARD   (0% off)

===== Demo_5_SwitchCase =====
USSD code 1  ->  Data Bundle   UGX  5,000
USSD code 2  ->  Voice Combo   UGX 10,000
USSD code 3  ->  Fiber Top-Up  UGX 25,000
USSD code 9  ->  INVALID CODE - session terminated

===== Demo_6_SwitchWithoutBreak =====
--- BROKEN switch (no break, no default) ---
Customer chose 1 but is charged: UGX 25000

--- CORRECT switch (break + default) ---
Customer chose 1 and is charged: UGX 5000

--- Missing default, invalid input 9 ---
Price after switch: -1  (silently unhandled - no branch ran)
```
