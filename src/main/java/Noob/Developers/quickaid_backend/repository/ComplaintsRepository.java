package Noob.Developers.quickaid_backend.repository;

import Noob.Developers.quickaid_backend.entity.Complaints;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ComplaintsRepository extends MongoRepository<Complaints, String> {
}
