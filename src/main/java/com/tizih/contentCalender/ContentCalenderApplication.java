package com.tizih.contentCalender;

import com.tizih.contentCalender.config.ContentCalenderProperties;
import com.tizih.contentCalender.model.Content;
import com.tizih.contentCalender.model.Status;
import com.tizih.contentCalender.model.Type;
import com.tizih.contentCalender.repository.ContentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@EnableConfigurationProperties(ContentCalenderProperties.class)
@SpringBootApplication
public class ContentCalenderApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContentCalenderApplication.class, args);
	}

//    @Bean
//    CommandLineRunner commandLineRunner(ContentRepository repository){
//        return args -> {
//            // Insert some data into the database
//            Content content = new Content(null,
//                    "Spring Course",
//                    "All about learning Spring in Java",
//                    Status.IDEA,
//                    Type.VIDEO,
//                    LocalDateTime.now(),
//                    null,
//                    "");
//
//            repository.save(content);
//        };
//    }


}


