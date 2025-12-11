package com.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("sg")
public class SGBat implements ICricketBat {

	public SGBat() {
		System.out.println("SGBat.SGBat()");
	}

	@Override
	public int scoreRuns() {
		System.out.println("SGBat.scoreRuns()");
		return new Random().nextInt(200);
	}

}