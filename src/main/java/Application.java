package main.java;

import java.util.List;
import java.util.Map;
import java.util.Set;

import main.java.models.GymVisit;
import main.java.models.GymVisit.SessionType;

public class Application {
	public static void main(String[] args) {
		List<GymVisit> list = GymProcessor.readFromFile("src/main/java/assets/gym_visits.csv");
		System.out.println(list);
		
		Runnable reportPrinter = () -> {
			System.out.println("Reading visits...");
			System.out.println("Printing report...");
			GymReportPrinter.printReport("gym_report.csv", List.copyOf(list));
			System.out.println("Finished.");
		};
		
		Thread reportThread = new Thread(reportPrinter);
		
		Set<String> uniqueUsers = SortingUtil.getUniqueEmails(list);
		System.out.println(uniqueUsers);
		
		
		Map<SessionType, Integer> visitsPerSessionType = SortingUtil.getVisitsPerSessionType(list);
		System.out.println(visitsPerSessionType);
		
		reportThread.start();
		try {
			reportThread.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		
		Map<String, Integer> caloriesBurnedPerMember = SortingUtil.getCaloriesBurnedPerMember(list);
		System.out.println(caloriesBurnedPerMember);
		
		
		List<String> topFiveRewardEarners = SortingUtil.getTopFiveRewardEarners(list);
		System.out.println(topFiveRewardEarners);
		
		
		SortingUtil.printOverTrainers(list);
		
		
		Map<Integer, Integer> visitsPerHour = SortingUtil.getVisitsPerHour(list);
		System.out.println(visitsPerHour);
		
		
		Map<Integer, Integer> peakHours = SortingUtil.getPeakHours(list);
		System.out.println(peakHours);
		SortingUtil.printPeakHours(list);
		
	
	}
}
