package Com.Super_Call;



class D {
	D() {
		System.out.println("A()-cons");
	}
}

class E extends D {

}

class F extends E {
	F(){
	
		System.out.println("B()-cons");
	}

}

public class Test2 {
	public static void main(String[] args) {
		new F();
	}
}


