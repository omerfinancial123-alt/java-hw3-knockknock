package exe3KnockKnock;
import java.net.*;
import java.io.*;

public class PortListener implements Runnable
{
	private int port;

	public PortListener(int port) {
		this.port = port;
	}

	@Override
	public void run()
	{
		ServerSocket serverSocket = null;
		try
		{
			serverSocket = new ServerSocket(port);
		}
		catch (IOException e)
		{
			System.err.println("Could not listen on port: " + port);
			System.exit(1);
		}

		while (true)
		{
			try
			{
				Socket clientSocket = serverSocket.accept();

				ClientHandler cHandler = new ClientHandler(clientSocket);
				Thread cThread = new Thread(cHandler);
				cThread.start();
			}
			catch (IOException e)
			{
				System.err.println("Accept failed.");
				System.exit(1);
			}
		}
	}
}