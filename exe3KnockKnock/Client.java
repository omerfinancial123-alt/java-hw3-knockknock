package exe3KnockKnock;

public class Client
{
	private String username;
	private String password;
	private String academicStatus;
	private int years;

	public Client(String username, String password, String academicStatus, int years) {
		this.username = username;
		this.password = password;
		this.academicStatus = academicStatus;
		this.years = years;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAcademicStatus() {
		return academicStatus;
	}

	public int getYears() {
		return years;
	}

	public void setYears(int years) {
		this.years = years;
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Client))
			return false;
		Client other = (Client) obj;
		return username.equals(other.username);
	}
}