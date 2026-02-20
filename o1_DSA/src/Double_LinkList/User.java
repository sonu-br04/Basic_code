package Double_LinkList;

public class User {
	public static void main(String[] args) {
		DoubleLinkedList d = new DoubleLinkedList() ;	
		
		d.add(10);
		d.add(20);
		d.add(30);
		d.add(40);
		d.add(50);
		
		d.display();
		System.out.println(d.size());
		System.out.println("************************");
		d.revDisplay();
	}

}
