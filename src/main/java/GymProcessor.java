package main.java;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;
import java.util.List;

import main.java.models.GymVisit;
import main.java.models.GymVisit.SessionType;

public class GymProcessor {
	
	public static List<GymVisit> readFromFile(String fileName) {
		int tried = 0;
		int success = 0;
		List<GymVisit> list = new LinkedList<>();
		try (var br = new BufferedReader(new FileReader(fileName))) {
			String line;
			br.readLine(); // skip ze headers
			while ((line = br.readLine()) != null) {
				try {
					tried++;
					var fields = line.split(",");
					var ID = fields[0];
					var email = fields[1];
					var name = fields[2];
					var membershipType = fields[3];
					var checkInTime = fields[4];
					var tempSessionType = fields[5];
					var duration = fields[6];
					var caloriesBurned = fields[7];
					
					// parse
					LocalDateTime checkIn = LocalDateTime.parse(checkInTime);
					int dur = Integer.parseInt(duration);
					int calories = Integer.parseInt(caloriesBurned);
					SessionType sessionType = SessionType.valueOf(tempSessionType.toUpperCase());
					
	
					
					GymVisit visitObject = null;
					
					switch (membershipType.toUpperCase()) {
						case "STANDARD" -> visitObject = GymVisit.createStandardVisit(ID, email, name, checkIn, sessionType, dur, calories);
						case "PREMIUM" -> visitObject = GymVisit.createPremiumVisit(ID, email, name, checkIn, sessionType, dur, calories);
						case "VIP" -> visitObject = GymVisit.createVIPVisit(ID, email, name, checkIn, sessionType, dur, calories);
						default -> System.err.println("Invalid membership type");
					}
					
					if (visitObject != null && list.add(visitObject)) {
						success++;
					}
					
				} catch (IllegalArgumentException | NullPointerException | DateTimeParseException e) {
					System.err.println("Cannot create object from this line");
					e.printStackTrace();
				}
			}
		} catch (IOException e) {
			System.err.println("Error writing to file");
			System.err.println(e.getMessage());
		}
		System.out.println("Attempted: " + tried);
		System.out.println("Successful: " + success);
		System.out.println("Unsuccessful: " + (tried - success));
		return list;
	}
}
