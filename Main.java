/** M2 Activity3
 * 
 */
package Exercise8;

/**
 * 
 */
public class Main {

	/**
	 * @param args
	 */
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        Car car1 = new Car();
        Car car2 = new Car("Lexus","Blue",2000);
        
        car1.setBrand("Honda");
        car1.setColor("Red");
        car1.setYear(1999);
        
              
        car1.info(car1);
        car2.info(car2);
        

	}

}
