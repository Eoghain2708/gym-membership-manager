package main.java.models;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.java.models.GymVisit.SessionType;

class TestPremiumVisit {
	PremiumVisit test;
	String ID;
	String email;
	String name;
	LocalDateTime checkIn;
	SessionType sessionType;
	int duration;
	int duration2;
	
	int caloriesBurned;
	

	@BeforeEach
	void setUp() throws Exception {
		ID = "V1003";
		email = "bob@bob.com";
		name = "harry";
		checkIn = LocalDateTime.now();
		sessionType = SessionType.SWIMMING;
		duration = 55;
		duration2 = 65;
		caloriesBurned = 300;
		
		test = GymVisit.createPremiumVisit(ID, email, name, checkIn, sessionType, duration, caloriesBurned);
	}

	@Test
	void testCalcRewardPoints() {
		assertEquals(7.5, test.getPoints());
		
		// with bonus
		var t1 = GymVisit.createPremiumVisit(ID, email, name, checkIn, sessionType, duration2, caloriesBurned);
		// 6 periods of 1.5 points each = 9
		assertEquals(14, t1.getPoints());
	}

}
