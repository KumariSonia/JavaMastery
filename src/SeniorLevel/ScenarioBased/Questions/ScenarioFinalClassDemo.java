package SeniorLevel.ScenarioBased.Questions;

final class SecurityToken {
	private final String tokenValue;

	public SecurityToken(String tokenValue) {
		super();
		if (tokenValue == null || tokenValue.isEmpty()) {
			throw new IllegalArgumentException("tokenvalue must not be blank");
		}
		this.tokenValue = tokenValue;
	}

	public String getTokenValue() {
		return tokenValue;
	}

}

public class ScenarioFinalClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		SecurityToken token = new SecurityToken("ABC123");

		System.out.println(" Token : " + token.getTokenValue());

	}

}
