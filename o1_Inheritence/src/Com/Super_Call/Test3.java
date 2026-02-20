package Com.Super_Call;

class AA{
	AA(int i ){
		System.out.println("A(int i )-cons: "+i);
	}
}
class BB extends AA{
	BB(int i ){
		super(i);
		System.out.println("B(int i )-cons " + i );
	}
}
class CC extends BB{
	CC(){
	super(20);
	System.out.println("C()-cons");
	} 
}
public class Test3 {
public static void main(String[] args) {
	new CC();
}
}
