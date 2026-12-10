////
// Name: Kevin Kaminski
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
//
// Description: Stores one finished aid estimate: a name for the scenario,
// the student's profile, and the results from the matching calculator.
////
package wasfa.model;

public class AidEstimate {

    private String name;
    private StudentProfile profile;
    private double perTermAward;
    private int termsPerYear;
    private boolean collegeBound;

    public AidEstimate(String name, StudentProfile profile) {
        this.name = name;
        this.profile = profile;

        WasfaCalculator calculator = SchoolCatalog.calculatorFor(profile.getSchoolChoice());
        this.perTermAward = calculator.calculateEstimatedAid(profile);
        this.termsPerYear = calculator.getTermsPerYear(profile);
        this.collegeBound = calculator.qualifiesForCollegeBound(profile);
    }

    public String getName() {
        return name;
    }

    public StudentProfile getProfile() {
        return profile;
    }

    public double getPerTermAward() {
        return perTermAward;
    }

    public int getTermsPerYear() {
        return termsPerYear;
    }

    public boolean isCollegeBound() {
        return collegeBound;
    }

    public double getAnnualAward() {
        return perTermAward * termsPerYear;
    }

    @Override
    public String toString() {
        return String.format("%s  |  %s  |  $%,.0f per year", name,
                SchoolCatalog.displayName(profile.getSchoolChoice()), getAnnualAward());
    }
}