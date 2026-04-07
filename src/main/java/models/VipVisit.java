package main.java.models;

import java.time.LocalDateTime;

public class VipVisit extends GymVisit {
	
	private static final double POINTS_PER_PERIOD = 2;
	private static final int BONUS = 10;
	private static final int CALORIES_BURNED_FOR_BONUS = 400;
	

	protected VipVisit(String vID, String me, String mn, LocalDateTime ch, SessionType st, int dur, int cal) {
		super(vID, me, mn, ch, st, dur, cal);
	}

	@Override
	public double calcRewardPoints() {
		double points = (getDurationMinutes() / MINUTES_BETWEEN_POINTS) * POINTS_PER_PERIOD;
		if (getCaloriesBurned() > CALORIES_BURNED_FOR_BONUS) {
			points += BONUS;
		}
		return points;
	}
	
	@Override
	protected String getMembershipType() {
		return "VIP";
	}
	
}
