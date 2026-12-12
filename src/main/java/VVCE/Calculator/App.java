package VVCE.Calculator;

/**
 * Hello world!
 */
public class App {
	
	public int add(int a, int b)
	{
		return a + b;
	}
	
	public int sub(int a , int b)
	{
		return a - b;
	}
	
    public static void main(String[] args) {
        System.out.println("Hello World!");
        App addition = new App();
        addition.add(4, 10);
        addition.sub(100,45);
        System.err.println("jayashree");
        
        
    }
}
