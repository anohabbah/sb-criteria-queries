package example.criteriaqueries;

import org.springframework.boot.SpringApplication;

public class TestCriteriaQueriesApplication {

    public static void main(String[] args) {
        SpringApplication.from(CriteriaQueriesApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
