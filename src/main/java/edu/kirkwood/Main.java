package edu.kirkwood;

import edu.kirkwood.dao.DAOFactory;
import edu.kirkwood.dao.flower.FlowerDAO;
import edu.kirkwood.model.flower.FlowerData;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    CommandLineRunner run() {
            return args -> {
                String commonName = "dahlia";
                FlowerDAO myDAO = (FlowerDAO) DAOFactory.getMyDAO();
                // After completing part 1, change List<String> to List<FlowerData>
                List<String> results = myDAO.search(commonName);
                if(results.isEmpty()) {
                    System.out.println("No flowers found for '" + commonName + "'.");
                } else {
                    results.forEach(System.out::println);
                }
        };
    }
}
