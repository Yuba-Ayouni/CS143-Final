package wasfa.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WasfaCalculatorTest {

    private final WasfaCalculator calculator = new WasfaCalculator() {
        @Override
        protected double getCollegeBoundCombinedMax(StudentProfile profile) {
            return 14000.0;
        }
    };

    @Test
    void testGetTermsPerYear() {
        StudentProfile semesterProfile = new StudentProfile(School.UW, 3, 40000.0, 15.0, 3.5, true, false, null, Term.Semester);
        assertEquals(2, calculator.getTermsPerYear(semesterProfile));

        StudentProfile quarterProfile = new StudentProfile(School.UW, 3, 40000.0, 15.0, 3.5, true, false, null, Term.Quarter);
        assertEquals(3, calculator.getTermsPerYear(quarterProfile));
    }

    @Test
    void testGetEnrollmentMultiplier() {
        assertEquals(1.0, calculator.getEnrollmentMultiplier(12.0, 2), 0.001);
        assertEquals(1.0, calculator.getEnrollmentMultiplier(15.0, 3), 0.001);
        assertEquals(0.5, calculator.getEnrollmentMultiplier(6.0, 2), 0.001);
        assertEquals(0.25, calculator.getEnrollmentMultiplier(3.0, 3), 0.001);
        assertEquals(0.17, calculator.getEnrollmentMultiplier(2.0, 2), 0.001);
        assertEquals(0.0, calculator.getEnrollmentMultiplier(1.5, 2), 0.001);
        assertEquals(0.0, calculator.getEnrollmentMultiplier(2.5, 3), 0.001);
    }

    @Test
    void testQualifiesForCollegeBound() {
        StudentProfile eligible = new StudentProfile(School.WWU, 3, 76000.0, 15.0, 3.5, true, false, null, Term.Quarter);
        assertTrue(calculator.qualifiesForCollegeBound(eligible));

        StudentProfile overIncome = new StudentProfile(School.WWU, 3, 76001.0, 15.0, 3.5, true, false, null, Term.Quarter);
        assertFalse(calculator.qualifiesForCollegeBound(overIncome));

        StudentProfile autoMaxAid = new StudentProfile(School.WWU, 3, 150000.0, 15.0, 3.5, true, false, null, Term.Quarter);
        autoMaxAid.addBenefit(Benefit.SNAP);
        assertTrue(calculator.qualifiesForCollegeBound(autoMaxAid));

        StudentProfile notScholar = new StudentProfile(School.WWU, 3, 40000.0, 15.0, 3.5, false, false, null, Term.Quarter);
        assertFalse(calculator.qualifiesForCollegeBound(notScholar));

        StudentProfile hasFelony = new StudentProfile(School.WWU, 3, 40000.0, 15.0, 3.5, true, true, null, Term.Quarter);
        assertFalse(calculator.qualifiesForCollegeBound(hasFelony));
    }

    @Test
    void testCalculateStandardWaGrantBase() {
        StudentProfile fullGrant = new StudentProfile(School.UW, 3, 70000.0, 15.0, 3.5, false, false, null, Term.Semester);
        assertEquals(13203.0, calculator.calculateStandardWaGrantBase(fullGrant), 0.001);

        StudentProfile sixtyPercent = new StudentProfile(School.WSU, 3, 75000.0, 15.0, 3.5, false, false, null, Term.Semester);
        assertEquals(12700.0 * 0.60, calculator.calculateStandardWaGrantBase(sixtyPercent), 0.001);

        StudentProfile tenPercent = new StudentProfile(School.WSU, 3, 100000.0, 15.0, 3.5, false, false, null, Term.Semester);
        assertEquals(12700.0 * 0.10, calculator.calculateStandardWaGrantBase(tenPercent), 0.001);

        StudentProfile zeroPercent = new StudentProfile(School.WSU, 3, 120000.0, 15.0, 3.5, false, false, null, Term.Semester);
        assertEquals(0.0, calculator.calculateStandardWaGrantBase(zeroPercent), 0.001);
    }

    @Test
    void testCalculateEstimatedAid() {
        StudentProfile standardStudent = new StudentProfile(School.UW, 3, 40000.0, 15.0, 3.5, false, false, null, Term.Semester);
        assertEquals(6602.0, calculator.calculateEstimatedAid(standardStudent), 0.001);

        StudentProfile cbStudent = new StudentProfile(School.WSU, 3, 40000.0, 6.0, 3.5, true, false, null, Term.Semester);
        assertEquals(3500.0, calculator.calculateEstimatedAid(cbStudent), 0.001);
    }
}
