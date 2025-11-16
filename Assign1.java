

 class ThreadOne extends Thread
{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.println("Running First Thread"+i);
			try{
				Thread.sleep(100);
			}catch(Exception e)
			{
				
			}
		}
	}
}
 class Threadtwo extends Thread
 {

		public void run()
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println("Running Second Thread"+i);
				try{
					Thread.sleep(100);
				}catch(Exception e)
				{
					
				}
			}
		} 
 }
public class Assign1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThreadOne t1=new ThreadOne();
		Threadtwo t2=new Threadtwo();
		t1.start();

		t2.start();
		

	}

}
