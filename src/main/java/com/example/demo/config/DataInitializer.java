package com.example.demo.config;

import com.example.demo.model.Course;
import com.example.demo.model.Job;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.JobRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(CourseRepository courseRepository, JobRepository jobRepository) {
        return args -> {
            // Adicionar cursos apenas se o banco estiver vazio
            if (courseRepository.count() == 0) {
                Course course1 = new Course();
                course1.setTitle("Spring Boot Completo");
                course1.setProvider("Udemy");
                course1.setHours(40);
                course1.setBadge("premium");
                courseRepository.save(course1);

                Course course2 = new Course();
                course2.setTitle("Java Básico ao Avançado");
                course2.setProvider("Alura");
                course2.setHours(60);
                course2.setBadge("premium");
                courseRepository.save(course2);

                Course course3 = new Course();
                course3.setTitle("Introdução ao Docker");
                course3.setProvider("YouTube");
                course3.setHours(8);
                course3.setBadge("gratuito");
                courseRepository.save(course3);

                System.out.println("✅ Cursos de exemplo adicionados!");
            }

            // Adicionar vagas apenas se o banco estiver vazio
            if (jobRepository.count() == 0) {
                Job job1 = new Job();
                job1.setTitle("Desenvolvedor Java Sênior");
                job1.setCompany("Tech Corp");
                job1.setLocation("São Paulo, SP");
                job1.setRemote(true);
                job1.setSeniority("Senior");
                job1.setUrl("https://example.com/job1");
                jobRepository.save(job1);

                Job job2 = new Job();
                job2.setTitle("Backend Developer (Spring Boot)");
                job2.setCompany("StartupXYZ");
                job2.setLocation("Remote");
                job2.setRemote(true);
                job2.setSeniority("Pleno");
                job2.setUrl("https://example.com/job2");
                jobRepository.save(job2);

                Job job3 = new Job();
                job3.setTitle("Desenvolvedor Full Stack");
                job3.setCompany("Digital Solutions");
                job3.setLocation("Rio de Janeiro, RJ");
                job3.setRemote(false);
                job3.setSeniority("Junior");
                job3.setUrl("https://example.com/job3");
                jobRepository.save(job3);

                System.out.println("✅ Vagas de exemplo adicionadas!");
            }
        };
    }
}
