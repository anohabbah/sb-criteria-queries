package example.criteriaqueries;

import org.springframework.boot.SpringApplication;

public class TestSbCriteriaQueriesApplication {

    public static void main(String[] args) {
        SpringApplication.from(SbCriteriaQueriesApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
