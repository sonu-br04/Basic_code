package Com.Super_Call;

class Aaa {
	Aaa(int i) {
		System.out.println("A(int i ) : " + i);
	}
}

class Bbb extends Aaa {
	Bbb(int i, int j) {
		super(10);
		System.out.println("B(int i , int j )" + i + " , " + j);
	}
}

class Ccc extends Bbb {

	Ccc() {
		super(20, 30);
		System.out.println("C() -cons ");
	}
}

public class Test4 {
	public static void main(String[] args) {
		new Ccc();
	}

}

