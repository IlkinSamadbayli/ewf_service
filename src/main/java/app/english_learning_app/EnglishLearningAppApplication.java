package app.english_learning_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class EnglishLearningAppApplication
		//extends SpringBootServletInitializer
{

	public static void main(String[] args) {
		SpringApplication.run(EnglishLearningAppApplication.class, args);
	}



//	@Override
//	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
//		return builder.sources(EnglishLearningAppApplication.class);
//	}
}
