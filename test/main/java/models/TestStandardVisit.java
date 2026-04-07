package main.java.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.java.models.GymVisit.SessionType;

class TestStandardVisit {
	
	StandardVisit test;
	
	String blank; // universal blank for fields that cannot be blank
	
	String validID;
	String nonDigitsID;
	String no_V_ID;
	String lowerCaseV_ID;
	
	String validMemberName;
	String illegalCharsName;
	String startsWithSpace;
	String endsWithSpace;
	
	String validEmail;
	String doesNotContainDot;
	String doesNotContainAt;
	String atAfterDot;
	
	LocalDateTime validCheckIn;
	LocalDateTime afterNow;
	
	SessionType validSessionType;
	// only invalid type is null;
	
	// universal fields for invalid int values
	int negative;
	int zero; 
	
	int validDuration;
	int moreThan240;
	
	int validCaloriesBurned;
	
	

	@BeforeEach
	void setUp() throws Exception {
		blank = "";
		negative = -1;
		zero = 0;
		
		validID = "V001";
		nonDigitsID = "V00D";
		no_V_ID = "D001";
		lowerCaseV_ID = "v001";
		
		validMemberName = "bob";
		illegalCharsName = "%bob";
		startsWithSpace = " bob";
		endsWithSpace = "bob ";
		
		validEmail = "bob@bob.com";
		doesNotContainDot = "bob@bobcom";
		doesNotContainAt = "bobbob.com";
		atAfterDot = "bob.bob@com";
		
		validCheckIn = LocalDateTime.now();
		afterNow = LocalDateTime.now().plus(3, ChronoUnit.DAYS);
		
		validSessionType = SessionType.CARDIO;
		
		validDuration = 100;
		moreThan240 = 250;
		
		validCaloriesBurned = 200;
		
		test = GymVisit.createStandardVisit(validID, validEmail, validMemberName, validCheckIn, 
				validSessionType, validDuration, validCaloriesBurned);
		
		
	}

	@Test
	void testCalcRewardPoints() {
		assertEquals(10, test.getPoints());
	}
	
	@Test
	void testRejectsInvalidIDS() {
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(nonDigitsID, validEmail, validMemberName, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(no_V_ID, validEmail, validMemberName, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(lowerCaseV_ID, validEmail, validMemberName, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(null, validEmail, validMemberName, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
	}
	
	@Test
	void testRejectsInvalidEmails() {
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, doesNotContainDot, validMemberName, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, doesNotContainAt, validMemberName, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, atAfterDot, validMemberName, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, blank, validMemberName, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, null, validMemberName, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
	}
	
	@Test 
	void testRejectsInvalidNames() {
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, illegalCharsName, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, startsWithSpace, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, endsWithSpace, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, blank, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, null, validCheckIn, 
					validSessionType, validDuration, validCaloriesBurned);
		});
	}
	
	@Test
	void rejectsInvalidCheckIn() {
		assertThrows(NullPointerException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, validMemberName, null, 
					validSessionType, validDuration, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, validMemberName, afterNow, 
					validSessionType, validDuration, validCaloriesBurned);
		});
	}
	
	@Test
	void rejectsInvalidSessionType() {
		assertThrows(NullPointerException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, validMemberName, validCheckIn, 
					null, validDuration, validCaloriesBurned);
		});
	}
	
	@Test
	void rejectsInvalidDuration() {
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, validMemberName, validCheckIn, 
					validSessionType, zero, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, validMemberName, validCheckIn, 
					validSessionType, negative, validCaloriesBurned);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, validMemberName, validCheckIn, 
					validSessionType, moreThan240 , validCaloriesBurned);
		});
	}
	
	@Test
	void rejectsInvalidCaloresBurned() {
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, validMemberName, validCheckIn, 
					validSessionType, validDuration, zero);
		});
		
		assertThrows(IllegalArgumentException.class, () -> {
			GymVisit.createStandardVisit(validID, validEmail, validMemberName, validCheckIn, 
					validSessionType, validDuration, negative);
		});
	}
	
	@Test
	void testCreateStandardVisit() {
		assertNotNull(test);
	}

	@Test
	void testGetVisitID() {
		assertEquals(validID, test.getVisitID());
	}

	@Test
	void testGetMemberEmail() {
		assertEquals(validEmail, test.getMemberEmail());
	}

	@Test
	void testGetPoints() {
		assertEquals(10, test.getPoints());
	}

	@Test
	void testGetMemberName() {
		assertEquals(validMemberName, test.getMemberName());
	}

	@Test
	void testGetCheckIn() {
		assertEquals(validCheckIn, test.getCheckIn());
	}

	@Test
	void testGetSessionType() {
		assertEquals(validSessionType, test.getSessionType());
	}

	@Test
	void testGetDurationMinutes() {
		assertEquals(validDuration, test.getDurationMinutes());
	}

	@Test
	void testGetCaloriesBurned() {
		assertEquals(validCaloriesBurned, test.getCaloriesBurned());
	}

}
