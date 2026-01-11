package Com.Constructor;


class B{
	
}

class C{
}
public class Test2 {
	public static void main(String[] args) {
		
		new B();
		//new B(10); // complie  time error because class b dose not contain 
	             	//parameter constructor 
		
		//new C(10);
		new C(); // complie  timr error 
		
	}

}
