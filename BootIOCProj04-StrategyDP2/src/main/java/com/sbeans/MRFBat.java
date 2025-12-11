package com.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("mrf")
public class MRFBat implements ICricketBat {

	public MRFBat() {
		System.out.println("MRFBat.MRFBat()");
	}

	@Override
	public int scoreRuns() {
		System.out.println("MRFBat.scoreRuns()");
		return new Random().nextInt(200);
	}

}
