# Qn.5 (d) (iv) — `if...else`: deduct or warn

**Independent unit.** This folder holds one file and nothing else depends on it.

> *"Uses an if...else block to deduct the payable amount from wallet balance or
> print an insufficient funds warning."*

```sh
javac Step_iv_WalletDeduction.java
java  Step_iv_WalletDeduction
```

Verified output is in `Output_iv.txt`. Exactly two mutually exclusive outcomes,
so the balance is compared once and mutated once — the failure branch performs
no deduction at all.
