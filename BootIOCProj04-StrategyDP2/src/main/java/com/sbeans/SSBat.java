package com.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("ss")
public class SSBat implements ICricketBat {

	public SSBat() {
		System.out.println("SSBat.SSBat()");
	}

	@Override
	public int scoreRuns() {
		System.out.println("SSBat.scoreRuns()");
		return new Random().nextInt(200);
	}

}