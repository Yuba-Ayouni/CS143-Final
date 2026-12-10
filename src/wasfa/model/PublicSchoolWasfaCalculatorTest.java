package wasfa.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PublicSchoolWasfaCalculatorTest {
    private final PublicSchoolWasfaCalculator publicCalculator = new PublicSchoolWasfaCalculator();

    @Test
    void testGPACollegeBoundEligible() {
        StudentProfile profile = new StudentProfile(School.EWU, 1, 30000.0, 12.0, 2.0,
                true, false, null, Term.Quarter);
        assertEquals(2845.0, publicCalculator.calculateEstimatedAid(profile), 0.001);
    }

    @Test
    void testStandardGrantWhenGPABelowTwo() {
        StudentProfile profile = new StudentProfile(School.EWU, 1, 30000.0, 12.0, 1.9,
                true, false, null, Term.Quarter);
        assertEquals(2678.0, publicCalculator.calculateEstimatedAid(profile), 0.001);
    }
}