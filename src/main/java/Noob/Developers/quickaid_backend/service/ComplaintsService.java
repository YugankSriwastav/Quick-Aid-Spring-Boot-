package Noob.Developers.quickaid_backend.service;
import Noob.Developers.quickaid_backend.entity.ComplaintStatus;
import Noob.Developers.quickaid_backend.entity.Complaints;
import Noob.Developers.quickaid_backend.exception.ComplaintNotFound;
import Noob.Developers.quickaid_backend.repository.ComplaintsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ComplaintsService {

    private final ComplaintsRepository complaintsRepository;

    public ComplaintsService(ComplaintsRepository complaintsRepository){
        this.complaintsRepository = complaintsRepository;
    }

    public Complaints createComplaint(Complaints complaints) {

        log.info("Your complaints priority is : {}",complaints.getPriority());


        return complaintsRepository.save(complaints);
    }

    public void updateComplaint(String CId){
        complaintsRepository.findById(CId);
    }

    public Complaints findById(String complaintId) {
      return complaintsRepository.findById(complaintId).orElseThrow(()->
              new ComplaintNotFound("Your Entered complaint Id" + complaintId +"not found"));
    }

    public List<Complaints> getAllComplaints(){
       return  complaintsRepository.findAll();
    }

}
