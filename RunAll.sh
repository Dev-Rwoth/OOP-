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
echo "===================== ALL CODE ANSWERS EXECUTED ====================="
