package Noob.Developers.quickaid_backend.service;
import Noob.Developers.quickaid_backend.entity.Complaints;
import Noob.Developers.quickaid_backend.exception.ComplaintNotFound;
import Noob.Developers.quickaid_backend.repository.ComplaintsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintsService {

    @Autowired
    ComplaintsRepository complaintsRepository;

    public Complaints createComplaint(Complaints complaints) {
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
