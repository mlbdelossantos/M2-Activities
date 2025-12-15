// seatwork: add your methods here
package Dec09Activity;

public abstract class Program {
	
	private String name;
	private boolean isRunning = false;
	
	public Program() {
		
	}
	
	public Program(String name) {
		this.name = name;
	}
	
	abstract void run();
	abstract void stop();
   
	public void setName(String name) {
		this.name = name;
	}
    String getName() {
	   return name;
   }
   
    void setisRunning(boolean isRunning) {
	   this.isRunning = isRunning;
   }
    boolean getisRunning() {
	   return isRunning;
   }
   
	
}