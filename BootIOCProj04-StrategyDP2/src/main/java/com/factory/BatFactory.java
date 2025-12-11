package com.factory;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.sbeans.ICricketBat;
import com.sbeans.MRFBat;
import com.sbeans.SGBat;
import com.sbeans.SSBat;

@Component("bat")
public class BatFactory implements FactoryBean<ICricketBat> {
	@Value("${bat.id}")
	private String id;

	@Override
	public ICricketBat getObject() throws Exception {
		System.out.println("id is : " + id);

		ICricketBat bat = switch (id) {
		case "mrf" -> new MRFBat();
		case "ss" -> new SSBat();
		case "sg" -> new SGBat();
		default -> throw new IllegalArgumentException("Invalid input...");
		};

		return bat;
	}

	@Override
	public Class<?> getObjectType() {

		return ICricketBat.class;
	}

}
