////
// Name: Kevin Kaminski
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
//
// Description: Helper methods that connect each School to the correct
// WasfaCalculator subclass, give each school a readable name, and build
// a comparison of one student's estimated aid at every school.
////
package wasfa.model;

import java.util.ArrayList;
import java.util.List;

public class SchoolCatalog {

    public static WasfaCalculator calculatorFor(School school) {
        if (school == School.CTC) {
            return new CTCWasfaCalculator();
        } else if (school == School.privSchool) {
            return new PrivateSchoolWasfaCalculator();
        } else {
            return new PublicSchoolWasfaCalculator();
        }
    }

    public static String displayName(School school) {
        switch (school) {
            case UW:
                return "University of Washington";
            case WSU:
                return "Washington State University";
            case WWU:
                return "Western Washington University";
            case EWU:
                return "Eastern Washington University";
            case CWU:
                return "Central Washington University";
            case privSchool:
                return "Private 4-year college";
            case CTC:
                return "Community or technical college";
            default:
                return school.name();
        }
    }

    public static List<AidEstimate> compareAllSchools(StudentProfile profile) {
        List<AidEstimate> results = new ArrayList<>();

        for (School school : School.values()) {
            StudentProfile copy = new StudentProfile(school, profile.getHouseholdSize(),
                    profile.getEstimatedIncome(), profile.getCredits(), profile.getGpa(),
                    profile.isCollegeBoundScholar(), profile.hasFelonyConviction(),
                    profile.getBenefits(), profile.getAcademicCalendar());

            results.add(new AidEstimate(displayName(school), copy));
        }

        return results;
    }
}