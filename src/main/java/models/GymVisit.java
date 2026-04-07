package main.java.models;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class GymVisit {
	public enum SessionType {
		CARDIO, WEIGHTS, YOGA, HIIT, SWIMMING
	}
	
	protected final static int MINUTES_BETWEEN_POINTS = 10;
	
	private final String visitID;
	private final String memberEmail;
	private final String memberName;
	private final LocalDateTime checkIn;
	private final SessionType sessionType;
	private final int durationMinutes;
	private final int caloriesBurned;
	private final double points;
	
	protected GymVisit(String vID, String me, String mn, LocalDateTime ch, SessionType st, int dur, int cal) {
		visitID = vID;
		if (me != null) {
			memberEmail = me.toLowerCase(); // lower case before storing
		} else {
			memberEmail = null; // will be caught by validation later
		}
		memberName = mn;	
		checkIn = ch;
		sessionType = st;
		durationMinutes = dur;
		caloriesBurned = cal;
		validate();
		points = calcRewardPoints();
	}
	
	
	public static StandardVisit createStandardVisit(String vID, String me, String mn, LocalDateTime ch, SessionType st, int dur, int cal) {
		return new StandardVisit(vID, me, mn, ch, st, dur, cal);
	}
	
	public static PremiumVisit createPremiumVisit(String vID, String me, String mn, LocalDateTime ch, SessionType st, int dur, int cal) {
		return new PremiumVisit(vID, me, mn, ch, st, dur, cal);
	}
	
	public static VipVisit createVIPVisit(String vID, String me, String mn, LocalDateTime ch, SessionType st, int dur, int cal) {
		return new VipVisit(vID, me, mn, ch, st, dur, cal);
	}
	
	
	
	public void displayVisit() {
		System.out.println(this.toString());
	}
	
	
	public String toCSV() {
		
		return String.format("%s,%s,%s,%s,%s,%s,%d,%d,%.2f", this.getVisitID(), this.getMemberEmail(), this.getMemberName(), this.getMembershipType(), this.getCheckIn().toString(),
				this.getSessionType().toString(), this.getDurationMinutes(), this.getCaloriesBurned(), this.getPoints());
		
	}
	
	abstract String getMembershipType();
	
	abstract double calcRewardPoints();
	

	@Override
	public String toString() {
		return "GymVisit [visitID=" + visitID + ", memberEmail=" + memberEmail + ", memberName=" + memberName
				+ ", checkIn=" + checkIn + ", sessionType=" + sessionType + ", durationMinutes=" + durationMinutes
				+ ", caloriesBurned=" + caloriesBurned + "]";
	}


	public final String getVisitID() {
		return visitID;
	}


	public final String getMemberEmail() {
		return memberEmail;
	}


	public final double getPoints() {
		return points;
	}


	public final String getMemberName() {
		return memberName;
	}



	public final LocalDateTime getCheckIn() {
		return checkIn;
	}


	public final SessionType getSessionType() {
		return sessionType;
	}



	public final int getDurationMinutes() {
		return durationMinutes;
	}



	public final int getCaloriesBurned() {
		return caloriesBurned;
	}




	private void validate() {
		validateVisitID();
		validateMemberName();
		validateEmail();
		validateCheckIn();
		validateSessionType();
		validateDurationMinutes();
		validateCaloriesBurned();
	}
	
	private void validateVisitID() {
		checkIsNullOrBlank(visitID);
		if (!visitID.startsWith("V")) {
			throw new IllegalArgumentException("Invalid Visit ID");
		}
		checkRemainingCharsAreDigits(visitID);
	}
	
	private void validateMemberName() {
		checkIsNullOrBlank(memberName);
		checkContainsIllegalChars(memberName);
		checkStartsWithSpace(memberName);
		checkEndsWithSpace(memberName);
	}
	
	private void validateEmail() {
		checkIsNullOrBlank(memberEmail);
		checkContainsAtAndDot(memberEmail);
		if (memberEmail.lastIndexOf("@") > memberEmail.lastIndexOf(".")) {
			throw new IllegalArgumentException("There must be a domain after the @");
		}
	}
	
	private void validateCheckIn() {
		Objects.requireNonNull(checkIn);
		if (checkIn.isAfter(LocalDateTime.now())) {
			throw new IllegalArgumentException("Invalid time");
		}
	}
	
	
	private void validateSessionType() {
		Objects.requireNonNull(sessionType);
	}
	
	private void validateDurationMinutes() {
		if (durationMinutes <= 0 || durationMinutes > 240 ) {
			throw new IllegalArgumentException("Valid duration is between 1 and 240 inclusive");
		}
	}
	
	private void validateCaloriesBurned() {
		if (caloriesBurned <= 0) {
			throw new IllegalArgumentException("Calories burned zero or negative");
		}
	}

	
	private static void checkIsNullOrBlank(String value) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException("Blank!");
		}
	}
	
	private static void checkContainsIllegalChars(String val) {
		for (int i = 0; i < val.length(); i++) {
			if (!Character.isAlphabetic(val.charAt(i)) && (val.charAt(i) != ' ')) {
				throw new IllegalArgumentException("Value cannot contain non alphabetic characters");
			}
		}
	}
	
	private static void checkStartsWithSpace(String val) {
		if (val.startsWith(" ")) {
			throw new IllegalArgumentException("Cannot start with space");
		}
	}
	
	private static void checkEndsWithSpace(String val) {
		if (val.endsWith(" ")) {
			throw new IllegalArgumentException("Cannot end with space");
		}
	}
	
	private static void checkRemainingCharsAreDigits(String val) {
		for (int i = 1; i < val.length(); i++) {
			if (!Character.isDigit(val.charAt(i)))  {
				throw new IllegalArgumentException("All chars after first must be numbers!");
			}
		}
	}
	
	private static void checkContainsAtAndDot(String val) {
		if (!val.contains("@") || !val.contains(".")) {
			throw new IllegalArgumentException("Email must contain @ and .");
		}
	}
	
	
	@Override
	public int hashCode() {
		return Objects.hash(caloriesBurned, checkIn, durationMinutes, memberEmail, memberName, sessionType, visitID);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		GymVisit other = (GymVisit) obj;
		return caloriesBurned == other.caloriesBurned && Objects.equals(checkIn, other.checkIn)
				&& durationMinutes == other.durationMinutes && Objects.equals(memberEmail, other.memberEmail)
				&& Objects.equals(memberName, other.memberName) && sessionType == other.sessionType
				&& Objects.equals(visitID, other.visitID);
	}

}
