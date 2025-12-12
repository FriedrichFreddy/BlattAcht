package h2;

public class SimpleList {
	public Node head;
	
	public SimpleList() {
		head = new Node(Integer.MIN_VALUE);
	}
	
	public Node getFirst() {
		return head.next;
	}
	
	public Node getLast() {
		if (head.next == null) {
			return null;
		}
		
		Node ende = head.next;
		while (ende.next != null) {
			ende = ende.next;
		}
		return ende;
	}
	
	public void append(int newValue) {
		Node a = new Node(newValue);
		if (head.next == null) {
			head.next = a;
		} else {
			Node last = getLast();
			if (last != null) {
				last.next = a;
			}
		}
	}
	
	public Node findFirst(int value) {
		Node b = head.next;
		while (b != null) {
			if (b.value == value) {
				return b;
			}
			b = b.next;
		}
		return null;
	}
	
	public boolean insertAfter(int preValue, int newValue) {
		Node vorher = findFirst(preValue);
		if (vorher == null) {
			return false;
		}
		Node c = new Node(newValue);
		c.next = vorher.next;
		vorher.next = c;
		return true;
	}
	
	public boolean delete(int value) {
        Node d = head;
        while (d.next != null) {
            if (d.next.value == value) {
                d.next = d.next.next;
                return true;
            }
            d = d.next;
        }
        return false;
    }
}
