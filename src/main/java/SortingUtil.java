package main.java;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import main.java.models.GymVisit;
import main.java.models.GymVisit.SessionType;

public class SortingUtil {
	public static <T extends GymVisit> Set<String> getUniqueEmails(List<T> list) {
		return list.stream().map(GymVisit::getMemberEmail).collect(Collectors.toSet());
	}
	
	public static <T extends GymVisit> Map<SessionType, Integer> getVisitsPerSessionType(List<T> list) {
		Map<SessionType, Integer> map = new HashMap<>();
		for (var visit : list) {
			map.merge(visit.getSessionType(), 1, Integer::sum);
		}
		return map;
	}
	
	public static <T extends GymVisit> Map<String, Integer> getCaloriesBurnedPerMember(List<T> list) {
		Map<String, Integer> map = new HashMap<>();
		for (var visit : list) {
			map.merge(visit.getMemberEmail(), visit.getCaloriesBurned(), Integer::sum);
		}
		return map;
	}
	
	public static<T extends GymVisit> List<String> getTopFiveRewardEarners(List<T> list) {
		// map list to Strings (names) in place of GymVisits and sort by points (ascending order)
		var copy = list.stream()
				.sorted(Comparator.comparingDouble(t -> t.getPoints()))
				.map(GymVisit::getMemberName)
				.toList();
		
		// reverse for descending order then convert to stream to quickly limit to 5 and remove duplicates
		// important that duplicates aren't removed in the first iteration as this causes multi-visitors to lose out
		return copy.reversed()
				.stream()
				.distinct()
				.limit(5)
				.toList();
	}
	
	protected static List<GymVisit> getOvertrainers(List<? extends GymVisit> list) {
		List<GymVisit> res = new ArrayList<>();
		Map<GymVisit, ArrayList<LocalDateTime>> map = new HashMap<>();	
		for (var user : list) {
			map.computeIfAbsent(user, k -> new ArrayList<LocalDateTime>()).add(user.getCheckIn());
		}
		
		for (var user : map.keySet()) {
			if (map.get(user).size() < 3) {
				continue;
			} 
			
			var firstCheckIn = map.get(user).get(0);
			var thirdCheckIn = map.get(user).get(2);
			Duration duration = Duration.between(firstCheckIn, thirdCheckIn);
			if (duration.toHours() <= 24) {
				res.add(user);
			}
		}
		return res;
	}
	
	public static Map<String, ArrayList<LocalDateTime>> getOvertrainers2(List<? extends GymVisit> list) {
		Map<String, ArrayList<LocalDateTime>> grouped = new HashMap<>();
		Map<String, ArrayList<LocalDateTime>> res = new HashMap<>();
		for (var visitor : list) {
			String key = visitor.getMemberName();
			LocalDateTime val = visitor.getCheckIn();
			
			grouped.merge(key, new ArrayList<>(List.of(val)), (existingList, newList) -> {
				existingList.addAll(newList);
				return existingList;
			});
		}
		
		for (var visitor : grouped.keySet()) {
				if (grouped.get(visitor).size() < 3) {
					continue;
				} 
				
				var firstCheckIn = grouped.get(visitor).get(0);
				var thirdCheckIn = grouped.get(visitor).get(2);
				Duration duration = Duration.between(firstCheckIn, thirdCheckIn);
				if (duration.toHours() <= 24) {
					res.put(visitor, grouped.get(visitor));
				}
			}
		return res;
	}
	
	public static void printOverTrainers(List<? extends GymVisit> list) {
		var overtrainers = getOvertrainers2(list);
		for (var visitor : overtrainers.keySet()) {
			var key = visitor;
			var val = overtrainers.get(visitor);
			System.out.println("OVERTRAINER DETECTED");
			System.out.println(key);
			for (var time : val) {
				System.out.println("Visit: " + time.toString());
			}
		}
	}
	
	protected static Map<Integer, Integer> getVisitsPerHour(List<? extends GymVisit> list) {
		Map<Integer, Integer> map = new HashMap<>();
		for (var visit : list) {
			map.merge(visit.getCheckIn().getHour(), 1, Integer::sum);
		}
		return map;
	}
	
	public static Map<Integer, Integer> getPeakHours(List<? extends GymVisit> list) {
		var map = getVisitsPerHour(list);
		HashMap<Integer, Integer> res = new HashMap<>();
		int max = 0;
		for (var value : map.values()) {
			max = Math.max(max, value);
		}
		
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			if (entry.getValue() == max) {
				res.put(entry.getKey(), entry.getValue());
			}
		}
		return res;
	}
	
	public static void printPeakHours(List<? extends GymVisit> list) {
		var map = getPeakHours(list);
		System.out.println("PEAK HOURS:");
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey()+":00 - " + entry.getValue() + " visits");
		}
	}
}
