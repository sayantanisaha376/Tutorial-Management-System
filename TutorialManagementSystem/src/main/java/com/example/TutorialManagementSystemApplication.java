package com.example;

import com.example.entity.Tutorial;
import com.example.repository.TutorialRepository;
import org.modelmapper.ModelMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class TutorialManagementSystemApplication implements CommandLineRunner {


    public static void main(String[] args) {
        SpringApplication.
                run(TutorialManagementSystemApplication.class, args);
    }
    private final TutorialRepository tutorialRepository;

    public TutorialManagementSystemApplication(TutorialRepository tutorialRepository) {
        this.tutorialRepository = tutorialRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        List<Tutorial> lt=List.of(
                Tutorial.builder().title("java").description("Java Programming Language").published(true).build(),
                Tutorial.builder().title("python").description("python Programming Language").published(true).build(),
                Tutorial.builder().title("Ruby").description("Ruby Programming Language").published(true).build(),
                Tutorial.builder().title("C++").description("C++ Programming Language").published(true).build(),
                Tutorial.builder().title("C").description("C Programming Language").published(true).build(),
                Tutorial.builder().title("Sql").description("SQL Programming Language").published(true).build()

        );
        tutorialRepository.saveAll(lt);
        System.out.println("-----------all saved---------------");
        tutorialRepository.findAll().forEach(System.out::println);
    }
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }


}

