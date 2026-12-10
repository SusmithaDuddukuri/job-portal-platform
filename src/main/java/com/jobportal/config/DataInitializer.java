package com.jobportal.config;

import com.jobportal.entity.*;
import com.jobportal.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final JobSeekerProfileRepository jobSeekerProfileRepository;
    private final EmployerProfileRepository employerProfileRepository;
    private final JobRepository jobRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           JobSeekerProfileRepository jobSeekerProfileRepository,
                           EmployerProfileRepository employerProfileRepository,
                           JobRepository jobRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jobSeekerProfileRepository = jobSeekerProfileRepository;
        this.employerProfileRepository = employerProfileRepository;
        this.jobRepository = jobRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        // Admin
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@jobportal.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setFirstName("System");
        admin.setLastName("Admin");
        admin.setRole("ADMIN");
        admin.setIsActive(true);
        userRepository.save(admin);

        // Employer 1
        User emp1 = new User();
        emp1.setUsername("techcorp");
        emp1.setEmail("hr@techcorp.com");
        emp1.setPassword(passwordEncoder.encode("employer123"));
        emp1.setFirstName("Rahul");
        emp1.setLastName("Sharma");
        emp1.setPhone("9876543210");
        emp1.setRole("EMPLOYER");
        emp1.setIsActive(true);
        emp1 = userRepository.save(emp1);

        EmployerProfile empProfile1 = new EmployerProfile();
        empProfile1.setUser(emp1);
        empProfile1.setCompanyName("TechCorp Solutions");
        empProfile1.setCompanyDescription("Leading software development company specializing in enterprise solutions and digital transformation.");
        empProfile1.setCompanyWebsite("https://techcorp.example.com");
        empProfile1.setIndustry("Information Technology");
        empProfile1.setCompanySize("201-500");
        empProfile1.setLocation("Bangalore, India");
        empProfile1.setIsVerified(true);
        empProfile1 = employerProfileRepository.save(empProfile1);

        // Employer 2
        User emp2 = new User();
        emp2.setUsername("innovate");
        emp2.setEmail("careers@innovate.com");
        emp2.setPassword(passwordEncoder.encode("employer123"));
        emp2.setFirstName("Priya");
        emp2.setLastName("Patel");
        emp2.setRole("EMPLOYER");
        emp2.setIsActive(true);
        emp2 = userRepository.save(emp2);

        EmployerProfile empProfile2 = new EmployerProfile();
        empProfile2.setUser(emp2);
        empProfile2.setCompanyName("Innovate Labs");
        empProfile2.setCompanyDescription("Startup building next-gen AI products.");
        empProfile2.setIndustry("Artificial Intelligence");
        empProfile2.setCompanySize("11-50");
        empProfile2.setLocation("Hyderabad, India");
        empProfile2.setIsVerified(true);
        empProfile2 = employerProfileRepository.save(empProfile2);

        // Job Seeker
        User seeker1 = new User();
        seeker1.setUsername("john_doe");
        seeker1.setEmail("john@example.com");
        seeker1.setPassword(passwordEncoder.encode("seeker123"));
        seeker1.setFirstName("John");
        seeker1.setLastName("Doe");
        seeker1.setPhone("9123456780");
        seeker1.setRole("JOB_SEEKER");
        seeker1.setIsActive(true);
        seeker1 = userRepository.save(seeker1);

        JobSeekerProfile seekerProfile1 = new JobSeekerProfile();
        seekerProfile1.setUser(seeker1);
        seekerProfile1.setHeadline("Full Stack Java Developer");
        seekerProfile1.setSummary("Passionate Java developer with 3+ years of experience in Spring Boot and microservices.");
        seekerProfile1.setSkills("Java, Spring Boot, MySQL, React, Docker, AWS");
        seekerProfile1.setExperience("3 years at ABC Corp as Software Engineer");
        seekerProfile1.setEducation("B.Tech Computer Science - 2021");
        seekerProfile1.setLocation("Bangalore, India");
        seekerProfile1.setExpectedSalary("8-12 LPA");
        seekerProfile1.setIsOpenToWork(true);
        jobSeekerProfileRepository.save(seekerProfile1);

        User seeker2 = new User();
        seeker2.setUsername("jane_smith");
        seeker2.setEmail("jane@example.com");
        seeker2.setPassword(passwordEncoder.encode("seeker123"));
        seeker2.setFirstName("Jane");
        seeker2.setLastName("Smith");
        seeker2.setRole("JOB_SEEKER");
        seeker2.setIsActive(true);
        seeker2 = userRepository.save(seeker2);

        JobSeekerProfile seekerProfile2 = new JobSeekerProfile();
        seekerProfile2.setUser(seeker2);
        seekerProfile2.setHeadline("Frontend Developer | React Specialist");
        seekerProfile2.setSummary("Creative frontend developer focused on building beautiful UIs.");
        seekerProfile2.setSkills("React, TypeScript, CSS, HTML, JavaScript, Redux");
        seekerProfile2.setExperience("2 years");
        seekerProfile2.setEducation("BCA - 2022");
        seekerProfile2.setLocation("Pune, India");
        seekerProfile2.setExpectedSalary("6-9 LPA");
        seekerProfile2.setIsOpenToWork(true);
        jobSeekerProfileRepository.save(seekerProfile2);

        // Sample Jobs
        Job job1 = new Job();
        job1.setTitle("Senior Java Developer");
        job1.setDescription("We are looking for an experienced Java developer to join our backend team. You will work on high-scale microservices and APIs.");
        job1.setRequirements("5+ years Java experience, Spring Boot, Microservices, MySQL/PostgreSQL, Docker knowledge preferred");
        job1.setResponsibilities("Design and develop backend services, write unit tests, code reviews, mentor juniors");
        job1.setLocation("Bangalore, India");
        job1.setJobType("FULL_TIME");
        job1.setExperienceLevel("SENIOR");
        job1.setSalaryMin("15");
        job1.setSalaryMax("25");
        job1.setCurrency("LPA");
        job1.setPositions(2);
        job1.setStatus("ACTIVE");
        job1.setEmployer(empProfile1);
        jobRepository.save(job1);

        Job job2 = new Job();
        job2.setTitle("Full Stack Developer (Spring + React)");
        job2.setDescription("Join our product team to build end-to-end features using Spring Boot and React.");
        job2.setRequirements("3+ years experience, Java, Spring Boot, React, REST APIs, Git");
        job2.setResponsibilities("Develop full stack features, collaborate with designers and product managers");
        job2.setLocation("Hyderabad, India");
        job2.setJobType("FULL_TIME");
        job2.setExperienceLevel("MID");
        job2.setSalaryMin("10");
        job2.setSalaryMax("18");
        job2.setCurrency("LPA");
        job2.setPositions(3);
        job2.setStatus("ACTIVE");
        job2.setEmployer(empProfile2);
        jobRepository.save(job2);

        Job job3 = new Job();
        job3.setTitle("Java Intern");
        job3.setDescription("Exciting internship opportunity for final year students passionate about Java development.");
        job3.setRequirements("Basic Java knowledge, willingness to learn Spring Boot, good problem solving skills");
        job3.setResponsibilities("Assist in development, write test cases, learn industry best practices");
        job3.setLocation("Remote");
        job3.setJobType("INTERNSHIP");
        job3.setExperienceLevel("ENTRY");
        job3.setSalaryMin("15000");
        job3.setSalaryMax("25000");
        job3.setCurrency("INR/month");
        job3.setPositions(5);
        job3.setStatus("ACTIVE");
        job3.setEmployer(empProfile1);
        jobRepository.save(job3);

        Job job4 = new Job();
        job4.setTitle("DevOps Engineer");
        job4.setDescription("Looking for a DevOps engineer to manage our cloud infrastructure and CI/CD pipelines.");
        job4.setRequirements("AWS/Azure, Docker, Kubernetes, Jenkins/GitHub Actions, Linux");
        job4.setResponsibilities("Maintain infrastructure, automate deployments, monitor systems");
        job4.setLocation("Bangalore, India");
        job4.setJobType("FULL_TIME");
        job4.setExperienceLevel("MID");
        job4.setSalaryMin("12");
        job4.setSalaryMax("20");
        job4.setCurrency("LPA");
        job4.setPositions(1);
        job4.setStatus("ACTIVE");
        job4.setEmployer(empProfile1);
        jobRepository.save(job4);

        System.out.println("========================================");
        System.out.println("Sample data initialized successfully!");
        System.out.println("Demo Accounts:");
        System.out.println("  Admin   -> username: admin     / password: admin123");
        System.out.println("  Employer-> username: techcorp  / password: employer123");
        System.out.println("  Employer-> username: innovate  / password: employer123");
        System.out.println("  Seeker  -> username: john_doe  / password: seeker123");
        System.out.println("  Seeker  -> username: jane_smith/ password: seeker123");
        System.out.println("========================================");
    }
}
