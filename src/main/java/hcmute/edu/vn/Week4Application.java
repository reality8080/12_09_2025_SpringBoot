package hcmute.edu.vn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;

@SpringBootApplication(scanBasePackages = { "hcmute.edu.vn.Controller", "hcmute.edu.vn.Service" })
@EnableJpaRepositories(basePackages = "hcmute.edu.vn.Repository")
public class Week4Application {

	public static void main(String[] args) {
		SpringApplication.run(Week4Application.class, args);
	}

	@Bean
	public InternalResourceViewResolver viewResolver() {


		 InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();


		 viewResolver.setViewClass(JstlView.class);


		 viewResolver.setPrefix("/WEB-INF/views/");


		 viewResolver.setSuffix(".jsp");


		 return viewResolver;


		 }
}
