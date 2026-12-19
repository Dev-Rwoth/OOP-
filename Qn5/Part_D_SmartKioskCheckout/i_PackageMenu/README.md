# Qn.5 (d) (i) — Menu + `switch`-case package selection

**Independent unit.** This folder holds one file and nothing else depends on it.

> *"Displays a menu and uses a switch-case statement to select a package
> (1 = Data Bundle at UGX 5,000; 2 = Voice Combo at UGX 10,000;
> 3 = Fiber Top-Up at UGX 25,000; default = invalid choice exit)."*

```sh
javac Step_i_PackageMenu.java
java  Step_i_PackageMenu
```

Verified output is in `Output_i.txt`. Every `case` ends in `break` so control
cannot fall through into a dearer tariff, and `default` rejects any code
outside 1–3 and exits the session.
