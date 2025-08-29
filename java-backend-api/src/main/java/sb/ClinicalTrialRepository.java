package sb;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


    @Repository
    public interface ClinicalTrialRepository extends CrudRepository<ClinicalTrial, String> {

    }

