#!/bin/sh
# Compiles and runs every Qn.1 code answer in order.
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

run_part "Part_A_Class_vs_Object" "PartA_Demo" "Qn.1 (a)  Class vs Object | Instance vs Static Variables"
run_part "Part_B_UML_Class_Diagram"    "PartB_Demo" "Qn.1 (b)  UML Class Diagram -> YouthParticipant & SkillingCohort"
run_part "Part_C_Static_vs_Instance"  "PartC_Demo" "Qn.1 (c)  Corrected static / instance implementation"

echo ""
echo "################################################################"
echo "#  Qn.1 (c)  Memory corruption proof (broken vs correct)"
echo "################################################################"
cd "$BASE/Part_C_Static_vs_Instance"
java MemoryCorruptionProof

echo ""
echo "################################################################"
echo "#  Qn.1 (c)  REAL COMPILER ERRORS from the faulty code"
echo "################################################################"
TMP="$BASE/Part_C_Static_vs_Instance/.errcheck"
mkdir -p "$TMP"
cp "$BASE/Part_C_Static_vs_Instance/FaultyYouthParticipant.java.BROKEN" "$TMP/FaultyYouthParticipant.java"
cp "$BASE/Part_C_Static_vs_Instance/BrokenFixAttempt.java.BROKEN"       "$TMP/BrokenFixAttempt.java"
echo ""
echo "--- ERROR 1: non-static method called from static main() ---"
javac "$TMP/FaultyYouthParticipant.java" 2>&1 || true
echo ""
echo "--- ERROR 2: static method reading a non-static variable ---"
javac "$TMP/BrokenFixAttempt.java" 2>&1 || true
rm -rf "$TMP"

echo ""
echo "================= ALL Qn.1 CODE ANSWERS EXECUTED ================="
