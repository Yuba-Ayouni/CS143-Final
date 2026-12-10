package wasfa.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrivateSchoolWasfaCalculatorTest {

    private final PrivateSchoolWasfaCalculator privCalculator = new PrivateSchoolWasfaCalculator();

    @Test
    void testGPACollegeBoundEligible() {
        StudentProfile profile = new StudentProfile(School.privSchool, 1, 30000.0, 12.0, 2.0, true, false, null, Term.Quarter);
        assertEquals(4484.0, privCalculator.calculateEstimatedAid(profile), 0.001);
    }

    @Test
    void testStandardGrantWhenGPABelowTwo() {
        StudentProfile profile = new StudentProfile(School.privSchool, 1, 30000.0, 12.0, 1.9, true, false, null, Term.Quarter);
        assertEquals(2159.0, privCalculator.calculateEstimatedAid(profile), 0.001);
    }
}
