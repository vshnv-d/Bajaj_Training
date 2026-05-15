
interface MyInterface{
	void sayHello();
}

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyInterface obj = ()->System.out.println("Hello Lambda");
		obj.sayHello();
	}

}
