package Noob.Developers.quickaid_backend.controller;

import Noob.Developers.quickaid_backend.dto.CronUpdateRequest;
import Noob.Developers.quickaid_backend.service.DynamicSchedulerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/private")
public class SchedulerController {


    @Autowired
    private DynamicSchedulerService dynamicSchedulerService;

    // now we want upadate

    @PostMapping("/updateCron")
    public ResponseEntity<String> updateCron(@RequestBody CronUpdateRequest cronUpdateRequest){
        dynamicSchedulerService.updateCronExpression(cronUpdateRequest.getTaskName(), cronUpdateRequest.getCronExpression());
        return ResponseEntity.ok("Cron Expression Updated");
    }

}
