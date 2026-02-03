package Noob.Developers.quickaid_backend.repository;

import Noob.Developers.quickaid_backend.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserRepositoryImp {

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User> findUser(){
        Query query = new Query();
        query.addCriteria(
                Criteria.where("userName").is("Yug")
        );
       List<User> user =  mongoTemplate.find(query, User.class);
       return user;
    }


     // write a query to find the users whose ages is  the greater than 20

//    public List<User> findSomeDetails(){
//        Query query = new Query();
//        query.addCriteria(
//                Criteria.where("age").gt(20)
//        );
//        List<User> users = mongoTemplate.find(query, User.class);
//        return  users;
//    }

    // write a query to find the user whose age is greater than 20 and name is Shubham

    public List<User> findUsers(){
        Query query = new Query();

        Criteria criteria = new Criteria();
        query.addCriteria(
                criteria.orOperator(
                        Criteria.where("age").gt(20),
                        Criteria.where("UserName").is("Shubham")
                )
        );

        List<User> users = mongoTemplate.find(query, User.class);
        return users;
    }

}
