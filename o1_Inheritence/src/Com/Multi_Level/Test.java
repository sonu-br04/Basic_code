package Com.Multi_Level;

class Animal{
	void eat() {
		System.out.println("______");
		System.out.println("Animal eat");
		
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog-bark");
		
	}
}
class BabyDog extends Dog{
	void weeping() {
		System.out.println("Baby Dog Weeping");
	}
}
public class Test{
	public static void main(String[] args) {
		
		Animal a = new Animal();
		a.eat();
		//a.bark(); // CTE
		
		Dog d = new Dog();
		d.eat();
		d.bark();
		//d.weeping();// CTE
		
		BabyDog b = new BabyDog() ;
		b.eat ();
		b.bark();
		b.weeping();
			
		}
	}
