package main.java.models;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.java.models.GymVisit.SessionType;

class TestVipVisit {
	
	VipVisit test;
	String ID;
	String email;
	String name;
	LocalDateTime checkIn;
	SessionType sessionType;
	int duration;;
	
	int caloriesBurned;
	int caloriesBurnedBonus;
	@BeforeEach
	void setUp() throws Exception {
		ID = "V1003";
		email = "bob@bob.com";
		name = "harry";
		checkIn = LocalDateTime.now();
		sessionType = SessionType.SWIMMING;
		duration = 61;
		caloriesBurned = 300;
		caloriesBurnedBonus = 401;
		
		test = GymVisit.createVIPVisit(ID, email, name, checkIn, sessionType, duration, caloriesBurned);
	}

	@Test
	void test() {
		assertEquals(12, test.getPoints());
		
		// with bonus
		var t1 = GymVisit.createVIPVisit(ID, email, name, checkIn, sessionType, 61, caloriesBurnedBonus);

		assertEquals(22, t1.getPoints());
	}

}
