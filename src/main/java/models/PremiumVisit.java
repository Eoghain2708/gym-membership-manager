package main.java.models;

import java.time.LocalDateTime;

public class PremiumVisit extends GymVisit {
	
	
	private static final double POINTS_PER_PERIOD = 1.5;
	private static final int BONUS = 5;
	private static final int DURATION_FOR_BONUS = 60;

	protected PremiumVisit(String vID, String me, String mn, LocalDateTime ch, SessionType st, int dur, int cal) {
		super(vID, me, mn, ch, st, dur, cal);
	}

	@Override
	public double calcRewardPoints() {
		double points = (getDurationMinutes() / MINUTES_BETWEEN_POINTS) * POINTS_PER_PERIOD;
		if (getDurationMinutes() > DURATION_FOR_BONUS) {
			points += BONUS;
		}
		return points;
	}
	
	@Override
	protected String getMembershipType() {
		return "PREMIUM";
	}
	
}
