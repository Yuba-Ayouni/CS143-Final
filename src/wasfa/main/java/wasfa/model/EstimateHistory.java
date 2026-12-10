////
// Name: Kevin Kaminski
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
//
// Description: Keeps the list of saved aid estimates in memory. Supports
// adding, removing, searching/filtering, and summary statistics.
////
package wasfa.model;

import java.util.ArrayList;
import java.util.List;

public class EstimateHistory {

    private ArrayList<AidEstimate> estimates = new ArrayList<>();

    public void add(AidEstimate estimate) {
        estimates.add(estimate);
    }

    public boolean remove(AidEstimate estimate) {
        return estimates.remove(estimate);
    }

    public int size() {
        return estimates.size();
    }

    public List<AidEstimate> filter(School school, String searchText) {
        List<AidEstimate> matches = new ArrayList<>();
        String search = searchText.trim().toLowerCase();

        for (AidEstimate estimate : estimates) {
            boolean schoolMatches = (school == null)
                    || estimate.getProfile().getSchoolChoice() == school;
            boolean nameMatches = estimate.getName().toLowerCase().contains(search);

            if (schoolMatches && nameMatches) {
                matches.add(estimate);
            }
        }

        return matches;
    }

    public static double averageAnnualAward(List<AidEstimate> list) {
        if (list.isEmpty()) {
            return 0.0;
        }

        double total = 0.0;
        for (AidEstimate estimate : list) {
            total += estimate.getAnnualAward();
        }
        return total / list.size();
    }

    public static AidEstimate highestAward(List<AidEstimate> list) {
        AidEstimate best = null;

        for (AidEstimate estimate : list) {
            if (best == null || estimate.getAnnualAward() > best.getAnnualAward()) {
                best = estimate;
            }
        }
        return best;
    }
}