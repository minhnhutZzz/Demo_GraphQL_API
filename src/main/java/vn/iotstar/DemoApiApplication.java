package vn.iotstar;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;


import vn.iotstar.config.StorageProperties;


@SpringBootApplication
@EnableConfigurationProperties(StorageProperties.class)
public class DemoApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApiApplication.class, args);
	}

	

}
