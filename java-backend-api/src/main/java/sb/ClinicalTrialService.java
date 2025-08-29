package sb;

import java.util.List;
import java.util.Optional;

public interface ClinicalTrialService {

    // Save operation
    ClinicalTrial saveClinicalTrial(ClinicalTrial clinicalTrial);

    // Read operation
    List<ClinicalTrial> fetchClinicalTrialList();

    Optional<ClinicalTrial> findById(String id);

    // Update operation
    ClinicalTrial updateClinicalTrial(ClinicalTrial clinicalTrial,
                                String clinicalTrialId);

    // Delete operation
    void deleteClinicalTrialById(String clinicalTrialId);
}

