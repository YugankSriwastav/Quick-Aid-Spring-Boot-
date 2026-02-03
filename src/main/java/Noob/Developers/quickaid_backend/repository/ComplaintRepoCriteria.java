package Noob.Developers.quickaid_backend.repository;

import Noob.Developers.quickaid_backend.entity.ComplaintStatus;
import Noob.Developers.quickaid_backend.entity.Complaints;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ComplaintRepoCriteria {

    @Autowired
    MongoTemplate mongoTemplate;

    // find by UserName

    public List<Complaints> updateByStatus(ComplaintStatus status){
        Query query = new Query();

        Criteria criteria = new Criteria();

        query.addCriteria(
                criteria.orOperator(
                        Criteria.where("complaintStatus").is(status)
                )
        );

        return mongoTemplate.find(query, Complaints.class);

    }
}
