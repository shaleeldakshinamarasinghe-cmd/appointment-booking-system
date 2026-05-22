package com.beautysalon.appointment_booking_system.config;

import com.beautysalon.appointment_booking_system.model.Service;
import com.beautysalon.appointment_booking_system.repository.ServiceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration  // Marks this class as a configuration class
public class DataSeeder {

    @Bean   // Creates a bean that runs when the application starts
    CommandLineRunner initDatabase(ServiceRepository repository) {

        // Lambda expression executed at application startup
        return args -> {

            // Check whether the services table is empty
            if (repository.count() == 0) {

                // Create first service object
                Service s1 = new Service();
                s1.setName("Classic Haircut");                          //Sets name of service 1
                s1.setCategory("Hair");                                 //Sets category of service 1
                s1.setEmoji("✂️");                                      //Sets icon of service 1
                s1.setDescription("Precision cut with styling");        //Sets description of service 1
                s1.setDuration("45 mins");                              //Sets time duration of service 1
                s1.setPrice(1500.0);                                    //Sets price of service 1

                // Create second service object
                Service s2 = new Service();
                s2.setName("Balayage");
                s2.setCategory("Hair");
                s2.setEmoji("🌸");
                s2.setDescription("Sun-kissed hand-painted color");
                s2.setDuration("3 hrs");
                s2.setPrice(12000.0);

                // Create third service object
                Service s3 = new Service();
                s3.setName("Deep Facial");
                s3.setCategory("Skin");
                s3.setEmoji("✨");
                s3.setDescription("Cleansing and hydration boost");
                s3.setDuration("60 mins");
                s3.setPrice(3500.0);

                // Create fourth service object
                Service s4 = new Service();
                s4.setName("Manicure");
                s4.setCategory("Nails");
                s4.setEmoji("💅");
                s4.setDescription("Nail shaping and polish");
                s4.setDuration("30 mins");
                s4.setPrice(1200.0);

                // Save all services into the database
                repository.saveAll(List.of(s1, s2, s3, s4));

                // Print confirmation message in console
                System.out.println(">> Default services seeded into the database.");
            }
        }
        ;
    }
}