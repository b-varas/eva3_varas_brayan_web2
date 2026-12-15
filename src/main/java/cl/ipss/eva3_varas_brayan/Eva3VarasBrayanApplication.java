package cl.ipss.eva3_varas_brayan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class Eva3VarasBrayanApplication {

	public static void main(String[] args) {
		SpringApplication.run(Eva3VarasBrayanApplication.class, args);
	}

}
