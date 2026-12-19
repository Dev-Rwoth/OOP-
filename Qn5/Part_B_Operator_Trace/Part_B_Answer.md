# Qn.5 (b) — Hand-Trace of the Operator Block (7 marks)

**Question:** Hand-trace the Java code block below step by step and write down
the exact final values of `a`, `b`, `c`, `res1`, `res2` and `status`.

```java
int a = 12, b = 5, c = 2;
int res1 = a / b + a % b * c;
int res2 = ++a - b-- + (c *= 3);
String status = (res1 > 10 && b == 4) ? "APPROVED" : "HOLD";
System.out.println(a + " | " + b + " | " + c + " | " + res1 + " | " + res2 + " | " + status);
```

Two **independent, separately runnable files** accompany this answer:

| Unit | File | Purpose |
|---|---|---|
| 1 | `OperatorTrace.java` | runs the question's block **verbatim** |
| 2 | `StepByStepTrace.java` | decomposes it one operator at a time |

---

## ANSWER — final values

| Variable | Final value |
|---|---|
| `a` | **13** |
| `b` | **4** |
| `c` | **6** |
| `res1` | **6** |
| `res2` | **14** |
| `status` | **"HOLD"** |

**Exact printed line:**

```
13 | 4 | 6 | 6 | 14 | HOLD
```

---

## Step-by-step trace

### Step 1 — `int a = 12, b = 5, c = 2;`

| a | b | c |
|---|---|---|
| 12 | 5 | 2 |

### Step 2 — `int res1 = a / b + a % b * c;`

`/`, `%` and `*` all share the same precedence level, which is **higher** than
`+`, and they associate left-to-right. The line is therefore read as
`(a / b) + ((a % b) * c)`.

| Sub-expression | Working | Value |
|---|---|---|
| `a / b` | `12 / 5` — **integer** division, so 2.4 is **truncated** toward zero | `2` |
| `a % b` | remainder of `12 / 5` | `2` |
| `(a % b) * c` | `2 * 2` | `4` |
| `res1` | `2 + 4` | **`6`** |

No operand in this line has a side effect, so **a, b and c are still 12, 5, 2.**

> The truncation is the trap: `12 / 5` is **not** 2.4. Both operands are `int`,
> so Java performs integer division and discards the fraction. This is the
> precision-loss hazard the kiosk scenario warns about — a tariff computed as
> `int / int` silently loses the fractional shilling.

### Step 3 — `int res2 = ++a - b-- + (c *= 3);`

Operands are evaluated **left to right**, and each side effect takes place
before the next operand is read.

| Operand | Side effect on the variable | Value contributed to the expression |
|---|---|---|
| `++a` | **pre**-increment: `a` becomes `13` **first** | `13` |
| `b--` | **post**-decrement: the **old** value is used, then `b` becomes `4` | `5` |
| `(c *= 3)` | compound assignment: `c` becomes `2 * 3 = 6` | `6` |

`res2 = 13 - 5 + 6 = ` **`14`**

State after this line:

| a | b | c | res1 | res2 |
|---|---|---|---|---|
| 13 | 4 | 6 | 6 | 14 |

> The distinction carrying the marks: `++a` **writes then reads** (contributes
> 13), while `b--` **reads then writes** (contributes 5, leaving 4 behind).

### Step 4 — `String status = (res1 > 10 && b == 4) ? "APPROVED" : "HOLD";`

| Operand | Working | Result |
|---|---|---|
| `res1 > 10` | `6 > 10` | **`false`** |
| `b == 4` | `4 == 4` | `true` — **never evaluated** |
| `false && …` | `&&` **short-circuits**: once the left operand is false the right is not evaluated at all | `false` |

The condition is `false`, so the ternary selects its **else** branch:
`status = ` **`"HOLD"`**.

> Note the near-miss: `b` really *is* 4, so the second test would have passed.
> The transaction is held purely because `res1` is 6, not greater than 10 — the
> integer truncation in Step 2 is what denied the approval.

### Step 5 — the `println`

```
13 | 4 | 6 | 6 | 14 | HOLD
```

---

## Summary table of the whole trace

| After line | a | b | c | res1 | res2 | status |
|---|---|---|---|---|---|---|
| 1 — declarations | 12 | 5 | 2 | — | — | — |
| 2 — `res1` | 12 | 5 | 2 | 6 | — | — |
| 3 — `res2` | **13** | **4** | **6** | 6 | **14** | — |
| 4 — ternary | 13 | 4 | 6 | 6 | 14 | **HOLD** |

---

## Machine verification

`OperatorTrace.java` runs the block exactly as printed in the question:

```
13 | 4 | 6 | 6 | 14 | HOLD

---------- FINAL VALUES ----------
a      = 13
b      = 4
c      = 6
res1   = 6
res2   = 14
status = HOLD
```

`StepByStepTrace.java` confirms every intermediate value:

```
START            : a=12  b=5  c=2

LINE 2  res1 = a / b + a % b * c
  a / b            = 2   <- integer division truncates 2.4 to 2
  a % b            = 2
  (a % b) * c      = 4
  res1             = 6
  a,b,c unchanged  : a=12  b=5  c=2

LINE 3  res2 = ++a - b-- + (c *= 3)
  ++a   : pre-increment  -> a is now 13, expression value = 13
  b--   : post-decrement -> expression value = 5, b is now 4
  c *= 3: compound assign -> c is now 6, expression value = 6
  res2  = 13 - 5 + 6 = 14

LINE 4  status = (res1 > 10 && b == 4) ? ...
  res1 > 10        = false   (6 > 10)
  b == 4           = true   <- TRUE, but && short-circuits and never evaluates it
  whole condition  = false  ->  status = HOLD

---------- FINAL VALUES ----------
13 | 4 | 6 | 6 | 14 | HOLD
```

The hand-trace and the executed program agree exactly.
