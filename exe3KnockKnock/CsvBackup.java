package exe3KnockKnock;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CsvBackup
{
	public static void save(List<Client> clients) {
		File file = newFile();
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(file)))
		{
			writer.write("username,password,academicStatus,years");
			writer.newLine();
			for (Client client : clients) {
				writer.write(client.getUsername() + "," + client.getPassword() + ","
						+ client.getAcademicStatus() + "," + client.getYears());
				writer.newLine();
			}
			System.out.println("Backup saved: " + file.getName());
		}
		catch (IOException e)
		{
			System.err.println("Backup failed: " + e.getMessage());
		}
	}

	// אם כבר יש קובץ מאותה שנייה, מוסיפים מספר לשם: _2, _3 וכן הלאה
	private static File newFile() {
		String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
		File file = new File("backup_" + date + ".csv");
		int number = 2;
		while (file.exists()) {
			file = new File("backup_" + date + "_" + number + ".csv");
			number++;
		}
		return file;
	}
}
