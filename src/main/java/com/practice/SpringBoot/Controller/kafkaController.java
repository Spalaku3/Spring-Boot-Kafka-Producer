package com.practice.SpringBoot.Controller;

import com.practice.SpringBoot.Service.kafkaService;
import com.practice.SpringBoot.model.Course;
import com.practice.SpringBoot.model.KafkaResposeEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class kafkaController {

    @Autowired
    private kafkaService kafkaService;

    @PostMapping("/addCourse")
    public ResponseEntity<KafkaResposeEntity> addCourse(@RequestBody Course course) {
        String message = kafkaService.sendMessage(course);
        return ResponseEntity.ok(new KafkaResposeEntity("Success",message, course));
    }
}
