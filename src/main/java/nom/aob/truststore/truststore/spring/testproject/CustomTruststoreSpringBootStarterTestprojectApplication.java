package nom.aob.truststore.truststore.spring.testproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CustomTruststoreSpringBootStarterTestprojectApplication {

	public static void main(String[] args) {

		// manual initializer addition test.. we do not need this, since context is automatically discovered.
//		SpringApplication app = new SpringApplication(CustomTruststoreSpringBootStarterTestprojectApplication.class);
//		app.addInitializers(new CustomTrustStoreSpringBootStarter());
//		app.run(args);

		SpringApplication app =
				new SpringApplication(CustomTruststoreSpringBootStarterTestprojectApplication.class);

		// Debug: print all loaded ApplicationContextInitializers
		app.addListeners(event -> {
			if (event instanceof org.springframework.boot.context.event.ApplicationStartingEvent) {
				System.out.println("=== ApplicationContextInitializers detected ===");
				app.getInitializers().forEach(init ->
						System.out.println(" -> " + init.getClass().getName()));
				System.out.println("===============================================");
			}
		});

		app.run(args);
	}

}
