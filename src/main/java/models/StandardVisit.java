package main.java.models;

import java.time.LocalDateTime;

public class StandardVisit extends GymVisit {
	
	private static final int POINTS_PER_PERIOD = 1;
	
	

	protected StandardVisit(String vID, String me, String mn, LocalDateTime ch, SessionType st, int dur, int cal) {
		super(vID, me, mn, ch, st, dur, cal);
	}
	
	
	
	
	
	@Override
	public double calcRewardPoints() {
		return (this.getDurationMinutes() / MINUTES_BETWEEN_POINTS) * POINTS_PER_PERIOD;
	}
	
	@Override
	protected String getMembershipType() {
		return "STANDARD";
	}

}
