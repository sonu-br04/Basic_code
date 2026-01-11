package Com.Constructor;

class Rectangle {

	int length;
	int breath;

	Rectangle(int l, int b) {

		length = l;
		breath = b;

	}

	void displayDimensions() {

		System.out.println("Length " + length + " Breath = " + breath);
	}

	void displayAera() {
		System.out.println("Area = " + (length * breath));
	}
}

public class Test3 {
	public static void main(String[] args) {

		Rectangle r1 = new Rectangle(10, 20);

		r1.displayDimensions();
		r1.displayAera();

	}
}
