#!/bin/sh
# Compiles and runs every code answer in order.
# Usage (Git Bash):  sh RunAll.sh
set -e
BASE="$(cd "$(dirname "$0")" && pwd)"

run_part () {
    DIR="$1"; MAIN="$2"; LABEL="$3"
    echo ""
    echo "################################################################"
    echo "#  $LABEL"
    echo "################################################################"
    cd "$BASE/$DIR"
    javac *.java
    java "$MAIN"
}

echo "================================================================"
echo "  QUESTION 1"
echo "================================================================"
run_part "Qn1/Part_A_Class_vs_Object"    "PartA_Demo" "Qn.1 (a)  Class vs Object | Instance vs Static Variables"
run_part "Qn1/Part_B_UML_Class_Diagram"  "PartB_Demo" "Qn.1 (b)  UML Class Diagram -> YouthParticipant & SkillingCohort"
run_part "Qn1/Part_C_Static_vs_Instance" "PartC_Demo" "Qn.1 (c)  Corrected static / instance implementation"

echo ""
echo "################################################################"
echo "#  Qn.1 (c)  Memory corruption proof (broken vs correct)"
echo "################################################################"
cd "$BASE/Qn1/Part_C_Static_vs_Instance"
java MemoryCorruptionProof

echo ""
echo "################################################################"
echo "#  Qn.1 (c)  REAL COMPILER ERRORS from the faulty code"
echo "################################################################"
TMP="$BASE/Qn1/Part_C_Static_vs_Instance/.errcheck"
mkdir -p "$TMP"
cp "$BASE/Qn1/Part_C_Static_vs_Instance/FaultyYouthParticipant.java.BROKEN" "$TMP/FaultyYouthParticipant.java"
cp "$BASE/Qn1/Part_C_Static_vs_Instance/BrokenFixAttempt.java.BROKEN"       "$TMP/BrokenFixAttempt.java"
echo ""
echo "--- ERROR 1: non-static method called from static main() ---"
javac "$TMP/FaultyYouthParticipant.java" 2>&1 || true
echo ""
echo "--- ERROR 2: static method reading a non-static variable ---"
javac "$TMP/BrokenFixAttempt.java" 2>&1 || true
rm -rf "$TMP"

echo ""
echo "================================================================"
echo "  QUESTION 2"
echo "================================================================"
run_part "Qn2/Part_A_Inheritance_Keywords"        "PartA_Demo" "Qn.2 (a)  Inheritance: extends, super and this"
run_part "Qn2/Part_B_Hierarchy_Constructors"      "PartB_Demo" "Qn.2 (b)  Hierarchy, super(...) chaining, this disambiguation"
run_part "Qn2/Part_C_Output_Trace"                "Qn2C_Trace" "Qn.2 (c)  Output trace: field hiding vs method overriding"
run_part "Qn2/Part_D_Composition_vs_Inheritance"  "PartD_Demo" "Qn.2 (d)  Composition over deep inheritance"

echo ""
echo "================================================================"
echo "  QUESTION 3  (SECTION B: PRACTICAL)"
echo "================================================================"
run_part "Qn3/Part_A_JDK_JRE_JVM"           "PlatformInspector" "Qn.3 (a)  JDK / JRE / JVM and the five execution phases"
run_part "Qn3/Part_B_Stack_vs_Heap"         "BillingSnippet"    "Qn.3 (b)  Billing snippet + Stack vs Heap diagram"
run_part "Qn3/Part_C_Broken_Program"        "TellerApp"         "Qn.3 (c)  Corrected TellerApp"

echo ""
echo "################################################################"
echo "#  Qn.3 (c)  REAL COMPILER ERRORS from the broken program"
echo "################################################################"
TMP3="$BASE/Qn3/Part_C_Broken_Program/.errcheck"
mkdir -p "$TMP3"
cp "$BASE/Qn3/Part_C_Broken_Program/tellerapp.java.BROKEN" "$TMP3/tellerapp.java"
echo ""
javac "$TMP3/tellerapp.java" 2>&1 || true
rm -rf "$TMP3"

echo ""
echo "################################################################"
echo "#  Qn.3 (d)  TellerReceiptGenerator (piped sample input)"
echo "################################################################"
cd "$BASE/Qn3/Part_D_TellerReceiptGenerator"
javac TellerReceiptGenerator.java
printf 'Nakato Sarah Nabirye\nTP-Link Archer Router\n12500.50\n4\n' | java TellerReceiptGenerator

echo ""
echo "================================================================"
echo "  QUESTION 5  (SELECTION STATEMENTS)"
echo "================================================================"
echo ""
echo "################################################################"
echo "#  Qn.5 (a)  Selection statements: six independent units"
echo "################################################################"
cd "$BASE/Qn5/Part_A_Selection_Statements"
javac *.java
for U in Demo_1_SimpleIf Demo_2_IfElse Demo_3_NestedIf \
         Demo_4_IfElseIfLadder Demo_5_SwitchCase Demo_6_SwitchWithoutBreak
do
    echo ""
    echo "----- $U -----"
    java "$U"
done

echo ""
echo "################################################################"
echo "#  Qn.5 (b)  Operator hand-trace  ->  13 | 4 | 6 | 6 | 14 | HOLD"
echo "################################################################"
cd "$BASE/Qn5/Part_B_Operator_Trace"
javac *.java
echo ""
echo "----- OperatorTrace (question's block, verbatim) -----"
java OperatorTrace
echo ""
echo "----- StepByStepTrace (operator by operator) -----"
java StepByStepTrace

echo ""
echo "################################################################"
echo "#  Qn.5 (c)  Three bugs in checkPromo: fixed method"
echo "################################################################"
cd "$BASE/Qn5/Part_C_Kiosk_Validation_Bugs"
javac CheckPromoFixed.java BugProof_ReferenceVsEquals.java
echo ""
echo "----- CheckPromoFixed -----"
java CheckPromoFixed
echo ""
echo "----- BugProof_ReferenceVsEquals -----"
java BugProof_ReferenceVsEquals

echo ""
echo "################################################################"
echo "#  Qn.5 (c)  REAL COMPILER ERROR from the broken snippet"
echo "################################################################"
TMP5="$BASE/Qn5/Part_C_Kiosk_Validation_Bugs/.errcheck"
mkdir -p "$TMP5"
cp "$BASE/Qn5/Part_C_Kiosk_Validation_Bugs/CheckPromoBroken.java.BROKEN" "$TMP5/CheckPromoBroken.java"
echo ""
javac "$TMP5/CheckPromoBroken.java" 2>&1 || true
rm -rf "$TMP5"

echo ""
echo "################################################################"
echo "#  Qn.5 (d)(i)  Menu + switch-case  [own folder: i_PackageMenu]"
echo "################################################################"
cd "$BASE/Qn5/Part_D_SmartKioskCheckout/i_PackageMenu"
javac Step_i_PackageMenu.java
printf '3\n' | java Step_i_PackageMenu
echo ""
echo "--- same unit, invalid choice (default branch) ---"
printf '7\n' | java Step_i_PackageMenu

echo ""
echo "################################################################"
echo "#  Qn.5 (d)(ii)  Verification + balance  [own folder]"
echo "################################################################"
cd "$BASE/Qn5/Part_D_SmartKioskCheckout/ii_StudentVerification"
javac Step_ii_StudentVerification.java
printf 'true\n48000.75\n' | java Step_ii_StudentVerification

echo ""
echo "################################################################"
echo "#  Qn.5 (d)(iii)  Nested if -> 12% discount  [own folder]"
echo "################################################################"
cd "$BASE/Qn5/Part_D_SmartKioskCheckout/iii_NestedIfDiscount"
javac Step_iii_NestedIfDiscount.java
printf '25000\ntrue\n' | java Step_iii_NestedIfDiscount
echo ""
echo "--- same unit, package below the UGX 10,000 threshold ---"
printf '5000\ntrue\n' | java Step_iii_NestedIfDiscount

echo ""
echo "################################################################"
echo "#  Qn.5 (d)(iv)  if...else -> debit or warning  [own folder]"
echo "################################################################"
cd "$BASE/Qn5/Part_D_SmartKioskCheckout/iv_WalletDeduction"
javac Step_iv_WalletDeduction.java
printf '22000\n48000.75\n' | java Step_iv_WalletDeduction
echo ""
echo "--- same unit, insufficient funds ---"
printf '22000\n5000\n' | java Step_iv_WalletDeduction

echo ""
echo "################################################################"
echo "#  Qn.5 (d)  SmartKioskCheckout  (full integrated program)"
echo "################################################################"
cd "$BASE/Qn5/Part_D_SmartKioskCheckout/Full_Integrated_Program"
javac SmartKioskCheckout.java
printf '3\ntrue\n48000.75\n' | java SmartKioskCheckout
echo ""
echo "--- insufficient funds scenario ---"
printf '1\ntrue\n4000\n' | java SmartKioskCheckout

echo ""
echo "===================== ALL CODE ANSWERS EXECUTED ====================="
