package sb;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClinicalTrialServiceImpl implements ClinicalTrialService {

    @Autowired
    private ClinicalTrialRepository clinicalTrialRepository;

    // Save operation
    @Override
    public ClinicalTrial saveClinicalTrial(ClinicalTrial clinicalTrial)
    {
        return clinicalTrialRepository.save(clinicalTrial);
    }

    // Read operation
    @Override public List<ClinicalTrial> fetchClinicalTrialList()
    {
        return (List<ClinicalTrial>) clinicalTrialRepository.findAll();
    }
    
    public Optional<ClinicalTrial> findById(String id){
        return clinicalTrialRepository.findById(id);
    }

    // Update operation
    @Override
    public ClinicalTrial
    updateClinicalTrial(ClinicalTrial clinicalTrial,
                     String clinicalTrialId)
    {

        ClinicalTrial depDB
                = clinicalTrialRepository.findById(clinicalTrialId)
                .get();

//        if (Objects.nonNull(clinicalTrial.getClinicalTrialName())
//                && !"".equalsIgnoreCase(
//                clinicalTrial.getClinicalTrialName())) {
//            depDB.setClinicalTrialName(
//                    clinicalTrial.getClinicalTrialName());
//        }
//
//        if (Objects.nonNull(
//                clinicalTrial.getClinicalTrialAddress())
//                && !"".equalsIgnoreCase(
//                clinicalTrial.getClinicalTrialAddress())) {
//            depDB.setClinicalTrialAddress(
//                    clinicalTrial.getClinicalTrialAddress());
//        }
//
//        if (Objects.nonNull(clinicalTrial.getClinicalTrialCode())
//                && !"".equalsIgnoreCase(
//                clinicalTrial.getClinicalTrialCode())) {
//            depDB.setClinicalTrialCode(
//                    clinicalTrial.getClinicalTrialCode());
//        }

        return clinicalTrialRepository.save(depDB);
    }

    // Delete operation
    @Override
    public void deleteClinicalTrialById(String clinicalTrialId)
    {
        clinicalTrialRepository.deleteById(clinicalTrialId);
    }
}
