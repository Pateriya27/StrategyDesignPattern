package com.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("cric")
public class Cricketer {
	@Autowired
	@Qualifier("bat")
	private ICricketBat bat;

	public Cricketer() {
		System.out.println("Cricketer.Cricketer()");
	}

	public void play() {
		System.out.println("Cricketer.play()");
		System.out.println("Total Runs : " + bat.scoreRuns());
	}
}
