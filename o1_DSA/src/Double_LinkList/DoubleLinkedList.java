package Double_LinkList;

public class DoubleLinkedList {
	Node head;
	int count = 0;
	Node tail;
//	Node tail;

	public void add(Object ele) {
		Node n = new Node(ele);
		if (head == null) {
			head = n;
			tail = head;
//			tail = head;
			count++;
			return;
		}
		Node curr = head;
		while (curr.next != null)
			curr = curr.next;
		curr.next = n;
		n.prev = curr;
		tail = curr;
//		tail = n;
		count++;
	}

	public int size() {
		return count;
	}

	public boolean isEmpty() {
		return count == 0;
	}

	public void display() {
		Node curr = head;
		while (curr != null) {
			System.out.println(curr.ele);
			curr = curr.next;
		}
	}
	
	public void revDisplay() {
		Node curr = tail;
		while(curr!=null) {
			System.out.println(curr.ele);
			curr = curr.prev;
		}
	}

//	public void revDisplay() {
//		Node curr = tail;
//		while (curr != null) {
//			System.out.println(curr.ele);
//			curr = curr.prev;
//		}
//	}
}
