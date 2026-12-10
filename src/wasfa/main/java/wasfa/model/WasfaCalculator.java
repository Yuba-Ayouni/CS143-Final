////
// Name: Yuba Ayouni
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
//
// Description: Abstract base class that stores WA Grant maximums and Median Family
// Income (MFI) caps, determines College Bound eligibility and enrollment intensity,
// and calculates a student's estimated per-term financial aid award.
////

package wasfa.model;

import java.util.HashMap;

public abstract class WasfaCalculator {

    public static final Term quarter = Term.Quarter;
    public static final Term semester = Term.Semester;

    public static final double publicCBIncome = 500.0;

    protected static final HashMap<School, Double> School_WAGrant_Max = createSchoolGrantMap();
    protected static final HashMap<Integer, Integer> MFI_60_Caps = createMFI60Map();
    protected static final HashMap<Integer, Integer> MFI_65_Caps = createMFI65Map();
    protected static final HashMap<Integer, Integer> MFI_70_Caps = createMFI70Map();
    protected static final HashMap<Integer, Integer> MFI_75_Caps = createMFI75Map();
    protected static final HashMap<Integer, Integer> MFI_100_Caps = createMFI100Map();

    //HashMap with list of schools and their max WASFA
    private static HashMap<School, Double> createSchoolGrantMap() {
        HashMap<School, Double> map = new HashMap<>();

        map.put(School.UW, 13203.0);
        map.put(School.WSU, 12700.0);
        map.put(School.WWU, 8804.0);
        map.put(School.EWU, 8035.0);
        map.put(School.CWU, 8615.0);
        map.put(School.privSchool, 6476.0);
        map.put(School.CTC, 5095.0);

        return map;
    }

    //Max amount of income per size of household to fit within the 60% MFI Cap
    //Same logic applies for the other HashMaps
    //MFI at or below 60% means eligible for full WASFA
    private static HashMap<Integer, Integer> createMFI60Map() {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, 43500);
        map.put(2, 57000);
        map.put(3, 70000);
        map.put(4, 83500);
        map.put(5, 97000);
        map.put(6, 110500);
        map.put(7, 113000);
        map.put(8, 115500);

        return map;
    }
    
    //MFI between 61% and 65% means eligible for 60% WASFA
    private static HashMap<Integer, Integer> createMFI65Map() {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, 47000);
        map.put(2, 61500);
        map.put(3, 76000);
        map.put(4, 90500);
        map.put(5, 105000);
        map.put(6, 119500);
        map.put(7, 122000);
        map.put(8, 125000);

        return map;
    }

    //MFI between 66% and 70% means eligible for 50% WASFA
    private static HashMap<Integer, Integer> createMFI70Map() {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, 50500);
        map.put(2, 66500);
        map.put(3, 82000);
        map.put(4, 97500);
        map.put(5, 113000);
        map.put(6, 128500);
        map.put(7, 131500);
        map.put(8, 134500);

        return map;
    }

    //MFI between 71% and 75% means eligible for 24.5% WASFA
    private static HashMap<Integer, Integer> createMFI75Map() {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, 54500);
        map.put(2, 71000);
        map.put(3, 88000);
        map.put(4, 104500);
        map.put(5, 121000);
        map.put(6, 138000);
        map.put(7, 141000);
        map.put(8, 144000);

        return map;
    }

    //MFI between 76% and 100% means eligible for 10% WASFA
    private static HashMap<Integer, Integer> createMFI100Map() {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, 72500);
        map.put(2, 94500);
        map.put(3, 117000);
        map.put(4, 139500);
        map.put(5, 161500);
        map.put(6, 184000);
        map.put(7, 188000);
        map.put(8, 192500);

        return map;
    }

    protected boolean meetsCollegeBoundGpa(StudentProfile profile) {
        return true;
    }

    public int getTermsPerYear(StudentProfile profile) {
        return quarter.equals(profile.getAcademicCalendar()) ? 3 : 2;
    }

    //Tests what term system is used (semester or quarter)
    //Then tests the enrollment intensity by how many credits you're
    //Enrolled in for the term (divide credits enrolled by 12, that's the multiplier)
    public double getEnrollmentMultiplier(double credits, int termsPerYear) {
        double minimumCredits = (termsPerYear == 3) ? 3.0 : 2.0;

        if (credits < minimumCredits) {
            return 0.0;
        }

        double roundedCredits = Math.round(credits * 2.0) / 2.0;
        double multiplier = roundedCredits / 12.0;
        multiplier = Math.round(multiplier * 100.0) / 100.0;

        return Math.min(multiplier, 1.0);
    }

    public boolean qualifiesForCollegeBound(StudentProfile profile) {
        if ((!profile.isCollegeBoundScholar()) || profile.hasFelonyConviction()) {
            return false;
        }

        int householdSize = Math.min(profile.getHouseholdSize(), 8);
        boolean incomeQualified = profile.hasAutoMaxAid() || profile.getEstimatedIncome() <= MFI_65_Caps.get(householdSize);

        return incomeQualified && meetsCollegeBoundGpa(profile);
    }

    protected abstract double getCollegeBoundCombinedMax(StudentProfile profile);

    //Calculates the amount of money eligible with just the WA Grant
    public double calculateStandardWaGrantBase(StudentProfile profile) {
        int householdSize = Math.min(profile.getHouseholdSize(), 8);
        double income = profile.getEstimatedIncome();

        double percentage = 0.0;

        if (income <= MFI_60_Caps.get(householdSize)) {
            percentage = 1.0;
        } else if (income <= MFI_65_Caps.get(householdSize)) {
            percentage = 0.60;
        } else if (income <= MFI_70_Caps.get(householdSize)) {
            percentage = 0.50;
        } else if (income <= MFI_75_Caps.get(householdSize)) {
            percentage = 0.245;
        } else if (income <= MFI_100_Caps.get(householdSize)) {
            percentage = 0.10;
        } else {
            percentage = 0.0;
        }

        double schoolMaximum = School_WAGrant_Max.get(profile.getSchoolChoice());

        return schoolMaximum * percentage;
    }

    public double calculateEstimatedAid(StudentProfile profile) {
        int termsPerYear = getTermsPerYear(profile);
        double enrollmentMultiplier = getEnrollmentMultiplier(profile.getCredits(), termsPerYear);

        double annualAward = 0.0;

        if (qualifiesForCollegeBound(profile)) {
            annualAward = getCollegeBoundCombinedMax(profile);
        } else {
            annualAward = calculateStandardWaGrantBase(profile);
        }

        double termAward = annualAward / termsPerYear;

        return Math.round(termAward * enrollmentMultiplier);
    }
}