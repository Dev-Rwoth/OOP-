/* Qn.2 (d) - A component object. YouthBeneficiary HAS-A MicroGrant.
 * All money rules live HERE, in one place, not scattered across a hierarchy. */

public class MicroGrant {

    private String grantRef;
    private double principal;
    private double disbursed;
    private String mobileMoneyNumber;
    private boolean approved;

    private static final double CEILING = 2_000_000.0;

    public MicroGrant(String grantRef, double principal, String mobileMoneyNumber) {
        this.grantRef          = grantRef;
        this.principal         = Math.min(principal, CEILING);
        this.disbursed         = 0.0;
        this.mobileMoneyNumber = mobileMoneyNumber;
        this.approved          = false;
    }

    public String  getGrantRef()  { return grantRef; }
    public double  getPrincipal() { return principal; }
    public double  getDisbursed() { return disbursed; }
    public double  getBalance()   { return principal - disbursed; }
    public boolean isApproved()   { return approved; }

    public void approve() { this.approved = true; }

    public boolean disburse(double amount) {
        if (!approved)               return false;
        if (amount <= 0)             return false;
        if (amount > getBalance())   return false;
        disbursed += amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("%s: UGX %,.2f of %,.2f disbursed [%s]",
                grantRef, disbursed, principal, approved ? "APPROVED" : "PENDING");
    }
}
