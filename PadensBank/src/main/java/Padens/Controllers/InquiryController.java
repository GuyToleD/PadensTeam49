package Padens.Controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Padens.Models.Inquiry;
import Padens.Services.InquiryService;

@RestController
@RequestMapping("/inquiries")
public class InquiryController {

    @Autowired
    private InquiryService inquiryService;

    private final Logger logger = LoggerFactory.getLogger(InquiryController.class);

    @PostMapping("")
    public ResponseEntity<Object> addInquiry(@RequestBody Inquiry inquiry) {
        try {
            inquiryService.addInquiry(inquiry);

            return ResponseEntity.status(HttpStatus.CREATED).body("Inquiry added successfully");
        } catch (Exception e) {
            logger.error("Error adding inquiry", e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to add inquiry");
        }
    }
}