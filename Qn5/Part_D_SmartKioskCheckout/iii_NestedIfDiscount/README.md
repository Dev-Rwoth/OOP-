# Qn.5 (d) (iii) — Nested `if`: the 12% student discount

**Independent unit.** This folder holds one file and nothing else depends on it.

> *"Uses a nested if to apply a 12% discount only if the user is a verified
> student AND the package price is >= UGX 10,000."*

```sh
javac Step_iii_NestedIfDiscount.java
java  Step_iii_NestedIfDiscount
```

Verified output is in `Output_iii.txt`. The outer `if` tests identity and the
inner `if` tests the tariff band, so each failure produces its own message
rather than one indistinguishable refusal. The percentage is taken on exact
whole shillings and rounded once, which is the precision guard the scenario
demands.
