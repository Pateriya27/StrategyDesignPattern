package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.sbeans.Cricketer;

@SpringBootApplication
public class BootIocProj04StrategyDpApplication {

	public static void main(String[] args) {
		try (ConfigurableApplicationContext ctx = SpringApplication.run(BootIocProj04StrategyDpApplication.class,
				args);) {
			Cricketer bean = ctx.getBean("cric", Cricketer.class);
			bean.play();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
