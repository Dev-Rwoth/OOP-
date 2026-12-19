/* ============================================================================
 * Qn.1 (a) - DRIVER / DEMONSTRATION PROGRAM
 * ----------------------------------------------------------------------------
 * Proves, with live output:
 *   1. ONE class  -> MANY objects
 *   2. Instance variables are independent per object
 *   3. Class (static) variables are shared by all objects
 *   4. Static members are usable BEFORE any object exists
 * ========================================================================== */

public class PartA_Demo {

    public static void main(String[] args) {

        System.out.println("\n########## 1. CLASS EXISTS BEFORE ANY OBJECT ##########\n");

        /* The CLASS is already loaded in the JVM. Its static members are alive.
           ZERO objects exist at this point - yet this call works. */
        YouthParticipant.printProgramSummary();

        System.out.println("\n########## 2. CLASS = BLUEPRINT, OBJECT = INSTANCE ##########\n");

        /* ONE blueprint (the class) stamps MANY distinct heap objects. */
        YouthParticipant nakato = new YouthParticipant(
                "CM900121ABCD", "Nakato Sarah", 22, "Gulu",    "Tailoring", 500000.0);

        YouthParticipant okello = new YouthParticipant(
                "CF880456EFGH", "Okello Brian", 25, "Mbarara", "Welding",   750000.0);

        YouthParticipant atim = new YouthParticipant(
                "CM010789IJKL", "Atim Grace",   19, "Lira",    "Coding",    600000.0);

        System.out.println("NationalID     | Name           | Age    | District  | Track      | Balance");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println(nakato);   // toString() overridden -> POLYMORPHISM
        System.out.println(okello);
        System.out.println(atim);

        System.out.println("\n########## 3. INSTANCE VARIABLES ARE INDEPENDENT ##########\n");

        System.out.printf("Before: Nakato = UGX %,.2f | Okello = UGX %,.2f%n",
                nakato.getGrantBalance(), okello.getGrantBalance());

        nakato.receiveGrant(300000.0);   // touches ONLY Nakato's heap object

        System.out.printf("After crediting Nakato 300,000:%n");
        System.out.printf("        Nakato = UGX %,.2f | Okello = UGX %,.2f  <-- unchanged%n",
                nakato.getGrantBalance(), okello.getGrantBalance());

        System.out.println("\n  => Each object owns a SEPARATE copy of grantBalance.");

        System.out.println("\n########## 4. CLASS (STATIC) VARIABLES ARE SHARED ##########\n");

        /* All three references report the SAME value: there is only one copy. */
        System.out.println("Read via the class name  : " + YouthParticipant.getTotalRegisteredYouths());
        System.out.println("Read via nakato's object : " + nakato.getTotalRegisteredYouths());
        System.out.println("Read via okello's object : " + okello.getTotalRegisteredYouths());
        System.out.println("Read via atim's object   : " + atim.getTotalRegisteredYouths());
        System.out.println("\n  => ONE shared copy. Correct national total = 3.");

        System.out.println("\n########## 5. ENCAPSULATION DEFENDS THE DATA ##########\n");

        /* grantBalance is private: this would NOT compile ->
           nakato.grantBalance = -999999;                                     */
        System.out.println("Attempting an illegal negative grant:");
        nakato.receiveGrant(-50000.0);

        System.out.println("Attempting to breach the UGX 2,000,000 ceiling:");
        nakato.receiveGrant(5_000_000.0);

        System.out.printf("Nakato's balance is still safe: UGX %,.2f%n", nakato.getGrantBalance());

        System.out.println("\n########## 6. POLYMORPHISM (OVERLOADED METHOD) ##########\n");

        System.out.println("Disbursing 400,000 to Atim in 4 equal instalments:");
        atim.receiveGrant(400000.0, 4);
        System.out.printf("Atim's balance: UGX %,.2f%n", atim.getGrantBalance());

        System.out.println("\n########## 7. FINAL NATIONAL POSITION ##########\n");
        YouthParticipant.printProgramSummary();
        System.out.println();
    }
}
