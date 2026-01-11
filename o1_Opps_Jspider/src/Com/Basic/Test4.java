package Com.Basic;

class D {

	int i;

	void m1() {
		D Obj = new D();
		System.out.println(Obj.i);
		System.out.println(i);
	}
}

public class Test4 {
	public static void main(String[] args) {
		D d1 = new D();
		d1.i = 10;
		d1.m1(); // p
	}
}