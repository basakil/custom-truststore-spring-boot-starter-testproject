package nom.aob.truststore.truststore.spring.testproject.config;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AConfigBean {

    public AConfigBean() {
        System.out.println("AConfigBean:AConfigBean(): Constructing.. ");
    }

    @Bean
    public Object dummyBean() {
        System.out.println("AConfigBean:dummyBean(): Constructing.. ");
        return new StringBuffer("AConfigBean:dummyBean()");
    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("AConfigBean:postConstruct().");
        // This is a good place for initialization logic that doesn't
        // depend on a specific bean's state.
    }
}
