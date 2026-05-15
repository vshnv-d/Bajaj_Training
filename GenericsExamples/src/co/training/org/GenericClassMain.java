package co.training.org;

public class GenericClassMain {
	public static void main(String[] args) {
		Box<String> box = new Box<>();
		box.set("Java");
		System.out.println(box.get());
	}
}

class Box<T>{
	T value;
	void set(T value) {
		this.value=value;
	}
	
	T get() {
		return value;
	}
}
