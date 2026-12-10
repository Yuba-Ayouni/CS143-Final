package wasfa.model;

public class PublicSchoolWasfaCalculator extends WasfaCalculator {

    @Override
    protected boolean meetsCollegeBoundGpa(StudentProfile profile) {
        return profile.getGpa() >= 2.0;
    }

    @Override
    protected double getCollegeBoundCombinedMax(StudentProfile profile) {
        return School_WAGrant_Max.get(profile.getSchoolChoice()) + publicCBIncome;
    }
}
