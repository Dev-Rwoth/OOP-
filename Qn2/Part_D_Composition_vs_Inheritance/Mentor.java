/* Qn.2 (d) - A component object. YouthBeneficiary HAS-A Mentor. */

public class Mentor {

    private String name;
    private String specialisation;
    private int    yearsExperience;
    private String contact;

    public Mentor(String name, String specialisation, int yearsExperience, String contact) {
        this.name            = name;
        this.specialisation  = specialisation;
        this.yearsExperience = yearsExperience;
        this.contact         = contact;
    }

    public String getName()           { return name; }
    public String getSpecialisation() { return specialisation; }
    public int    getYearsExperience(){ return yearsExperience; }
    public String getContact()        { return contact; }

    public double facilitationFee() {
        return 400_000.0 + (yearsExperience * 25_000.0);
    }

    @Override
    public String toString() {
        return name + " (" + specialisation + ", " + yearsExperience + " yrs)";
    }
}
