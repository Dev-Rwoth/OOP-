# Qn.5 (d) (ii) — Student verification status + wallet balance

**Independent unit.** This folder holds one file and nothing else depends on it.

> *"Prompts for student verification status (boolean) and wallet balance
> (double)."*

```sh
javac Step_ii_StudentVerification.java
java  Step_ii_StudentVerification
```

Verified output is in `Output_ii.txt`. `nextBoolean()` accepts only the literals
`true`/`false` in any letter case, so a verification flag cannot be poisoned with
junk; `nextDouble()` matches the specified `double` balance.
