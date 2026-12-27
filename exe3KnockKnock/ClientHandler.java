package exe3KnockKnock;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.io.IOException;


public class ClientHandler  implements Runnable
{
	private Socket clientSocket;

	public ClientHandler(Socket clientSocket) {
		this.clientSocket = clientSocket;
	}

	@Override
	public void run()
	{
		String name = "Client " + clientSocket.getPort();
		Thread.currentThread().setName(name);
		System.out.println(name + " connected to port " + clientSocket.getLocalPort());

		try (Socket socket = clientSocket;
			PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
			BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream())))
		{
			if (clientSocket.getLocalPort() == 4445)
			{
				new RuppinRegistrationProtocol(in, out).start();
			}
			else
			{
				String inputLine, outputLine;
				KnockKnockProtocol kkp = new KnockKnockProtocol();

				outputLine = kkp.processInput(null);
				System.out.println("[" + name + "] Server: " + outputLine);
				out.println(outputLine);

				while ((inputLine = in.readLine()) != null)
				{
					System.out.println("[" + name + "] Client: " + inputLine);
					if (inputLine.equals("q"))
						break;

					outputLine = kkp.processInput(inputLine);
					System.out.println("[" + name + "] Server: " + outputLine);
					out.println(outputLine);
				}
			}
		}
		catch (IOException e)
		{
			System.err.println(name + ": Connection failed.");
		}
		System.out.println(name + " disconnected");
	}
}
