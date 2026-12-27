package exe3KnockKnock;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

public class RuppinRegistrationProtocol
{
	private BufferedReader in;
	private PrintWriter out;

	public RuppinRegistrationProtocol(BufferedReader in, PrintWriter out) {
		this.in = in;
		this.out = out;
	}

	public void start() throws IOException {
		if (askYesNo("Do you want to register? (yes/no)"))
			register();
		else
			login();
	}

	private void register() throws IOException {
		String username = ask("Enter a username:");
		while (ClientList.exists(username))
			username = ask("Name not OK. Username exists. Choose a different name:");

		String password = askPassword("Checking name... OK. Enter a strong password:");
		String status = ask("Password accepted. What is your academic status? (student/teacher/other)");
		int years = Integer.parseInt(ask("How many years have you been at Ruppin?"));

		while (!ClientList.add(new Client(username, password, status, years)))
			username = ask("Name not OK. Username exists. Choose a different name:");

		send("Registration complete.");
	}

	private void login() throws IOException {
		Client client = ClientList.login(ask("Username:"), ask("Password:"));
		while (client == null)
			client = ClientList.login(ask("Wrong username or password. Username:"), ask("Password:"));

		boolean wantsUpdate = askYesNo("Welcome back, " + client.getUsername() + "."
				+ " Last time you defined yourself as " + client.getAcademicStatus()
				+ " for " + client.getYears() + " years."
				+ " Do you want to update your information? (yes/no)");

		if (wantsUpdate)
			update(client);
		else
			send("Bye.");
	}

	private void update(Client client) throws IOException {
		String message = "";   // אישור שמצורף לתחילת השאלה הבאה

		if (askYesNo("Do you want to change your username? (yes/no)")) {
			String name = ask("Enter new username:");
			while (!ClientList.changeUsername(client, name))
				name = ask("Name not OK. Username exists. Choose a different name:");
			message = "Username updated successfully. ";
		}

		if (askYesNo(message + "Do you want to change your password? (yes/no)")) {
			ClientList.changePassword(client, askPassword("Enter new password:"));
			message = "Password updated successfully. ";
		} else {
			message = "";
		}

		if (askYesNo(message + "Do you want to update your years of study? (yes/no)")) {
			ClientList.changeYears(client, Integer.parseInt(ask("Enter number of years:")));
			message = "Years of study updated successfully. ";
		} else {
			message = "";
		}

		send(message + "Thanks. Your information has been updated.");
	}

	// שולחת הודעה ללקוח ומדפיסה אותה במסך השרת
	private void send(String message) {
		System.out.println("[" + Thread.currentThread().getName() + "] Server: " + message);
		out.println(message);
	}

	// שולחת שאלה ומחזירה את התשובה
	private String ask(String question) throws IOException {
		send(question);
		String answer = in.readLine();
		if (answer == null)
			throw new IOException("Client disconnected");
		System.out.println("[" + Thread.currentThread().getName() + "] Client: " + answer);
		return answer;
	}

	private boolean askYesNo(String question) throws IOException {
		return ask(question).equals("yes");
	}

	private String askPassword(String question) throws IOException {
		String password = ask(question);
		while (!isStrong(password))
			password = ask("Weak password. Use at least 9 characters, with a capital letter, a small letter and a digit:");
		return password;
	}

	private boolean isStrong(String p) {
		return p.length() >= 9
				&& p.matches(".*[A-Z].*")
				&& p.matches(".*[a-z].*")
				&& p.matches(".*[0-9].*");
	}
}