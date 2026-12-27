package exe3KnockKnock;

public class KnockKnockServer
{
	public static void main(String[] args)
	{
		new Thread(new PortListener(4444)).start();
		new Thread(new PortListener(4445)).start();
	}
}