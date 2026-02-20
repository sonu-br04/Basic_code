package Com.Hirarical;

class Card {
	String name;
	int CardNum;
	String type;

}

class CreditCard extends Card {
	int cvv;
	int limit;

	public void display() {
		System.out.println("Card Name " + name);
		System.out.println("Card Number" + CardNum);
		System.out.println("Card Type " + type);
		System.out.println("Card cvv" + cvv);
		System.out.println("Card limit" + limit);
	}
}

class DebitCard extends Card {
	int bal;

	public void dish() {

		System.out.println("Card Name " + name);
		System.out.println("Card Number" + CardNum);
		System.out.println("Card Type " + type);
		System.out.println("Balannce " + bal);

	}

}

public class Demo {
	public static void main(String[] args) {

		CreditCard c = new CreditCard();
		c.name = "Sbi";
		c.CardNum = 987536;
		c.type = "Rupey";
		c.cvv = 111;
		c.limit = 500000;
		c.display();

		System.out.println("================");
		DebitCard d = new DebitCard();
		d.name = "Sbi";
		d.CardNum = 987536;
		d.type = "Rupey";
		d.bal = 47900;
		d.dish();

	}
}
