package Padens.Services;

import Padens.Models.Inquiry;
import Padens.Repositories.InquiryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;

@Service
public class InquiryService {

    @Autowired
    private InquiryRepository inquiryRepository;

    final Logger logger = LoggerFactory.getLogger(CategoryService.class);

    public void addInquiry(Inquiry inquiry) throws SQLException {
        logger.info("Adding new Inquiry");

        inquiryRepository.addInquiry(inquiry);
    }
}
