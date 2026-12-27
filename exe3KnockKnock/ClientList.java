package exe3KnockKnock;

import java.util.ArrayList;
import java.util.List;

public class ClientList
{
	private static List<Client> clientState = new ArrayList<>();

	public static synchronized boolean exists(String username) {
		return clientState.contains(new Client(username, "", "", 0));
	}

	public static synchronized boolean add(Client client) {
		if (clientState.contains(client))
			return false;
		clientState.add(client);
		if (clientState.size() % 3 == 0)
			CsvBackup.save(clientState);
		return true;
	}

	public static synchronized Client login(String username, String password) {
		for (Client client : clientState) {
			if (client.getUsername().equals(username) && client.getPassword().equals(password))
				return client;
		}
		return null;
	}

	public static synchronized boolean changeUsername(Client client, String newUsername) {
		if (exists(newUsername))
			return false;
		client.setUsername(newUsername);
		return true;
	}

	public static synchronized void changePassword(Client client, String newPassword) {
		client.setPassword(newPassword);
	}

	public static synchronized void changeYears(Client client, int newYears) {
		client.setYears(newYears);
	}
}
