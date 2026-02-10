public class Stack<E> extends MyAbstractList<E> {
	public Node<E> current;

	/** Create a default list */
	public Stack() {
	}

	/** Create a list from an array of objects */
	public Stack(E[] objects) {
		super(objects);
	}

	/** Return the current element in the list */
	public E getCurrent() {
		if (size == 0)
			return null;
		else
			return current.element;
	}

	/** Return the element from this list at the specified index */
	public E get(int index) {
		if (size == 0 || index > size)
			return null;
		else if (index == 0)
			return current.element;
		else {
			Node<E> tmp = current.next;
			for (int i = 1; i < index; i++)
				tmp = tmp.next;
			return tmp.element;
		}
	}

	/** Add an element to the list */
	public void push(E e) {
		Node<E> newNode = new Node<>(e); // Create a new node
		if (current == null) { // The new node is the only node in list
			current = newNode;
			current.next = null;
		} else {
			newNode.next = current; // link the new node with the next of current
			current = newNode; // current points to the new node
		}
		size++; // Increase list size
	}

	public void pop() {
		if (current == null) {
			return;
		}
		current = current.next;
	}

	/** Add a new element after a specified element in this list. */
	public void addAfter(E key, E e) {
		if (current.equals(key))
			push(e); // Insert just after current
		else { // Insert in the middle
			Node<E> newNode = new Node<>(e), // Create a new node
					tmp = current.next;
			boolean found = false;
			do {
				if (tmp.equals(key))
					found = true;
				else
					tmp = tmp.next;
			} while (tmp != current && !found);
			newNode.next = tmp.next;
			tmp.next = newNode;
			size++;
		}
	}

	public boolean find(E e) {
		Node<E> tmp = current;
		while (tmp != null) {
			if (tmp.element.equals(e)) {
				return true;
			}
			tmp = tmp.next;
		}
		return false;
	}

	public void printWords() {
		System.out.println("\n");
		for (int i = 0; i < size; i++) {
			Node<E> tmp = current;
			for (int j = 0; j < (size - i) - 1 || tmp == null; j++) {
				tmp = tmp.next;
			}
			System.out.println("\t- " + tmp.element + " -");
		}
	}

	public void print() {
		if (size == 0) {
			return;
		}
		Node<E> tmp = current;
		while (tmp != null) {
			System.out.println(tmp.element);
			tmp = tmp.next;
		}
		System.out.print("\n");
	}

	@Override
	public boolean remove(E e) {
		boolean deleted = false;
		if (size == 1 && current.element.equals(e)) {
			clear();
			deleted = true;
		} else {
			Node<E> previous = current, tmp = current.next;
			do {
				if (tmp.element.equals(e)) {
					previous.next = tmp.next;
					size--;
					if (tmp.equals(current))
						current = current.next;
					deleted = true;
				} else {
					tmp = tmp.next;
					previous = previous.next;
				}
			} while (tmp != current.next && !deleted);
		}
		return deleted;
	}

	@Override
	public String toString() {
		StringBuilder result = new StringBuilder("[");
		if (!isEmpty()) {
			Node<E> tmp = current;
			do {
				result.append(tmp.element);
				tmp = tmp.next;
				result.append(", "); // Separate two elements with a comma
			} while (tmp != current);
		}
		result.append("]\n"); // Insert the closing ] in the string
		return result.toString();
	}

	@Override /** Clear the list */
	public void clear() {
		size = 0;
		current = null;
	}

	@Override /** Return true if this list contains the element e */
	public boolean contains(E e) {
		if (size == 0)
			return false;
		else {
			Node<E> tmp = current;
			do {
				if (tmp.element.equals(e))
					return true;
				tmp = tmp.next;
			} while (tmp != current);
		}
		return false;
	}

	public int NumberOfOccurrencesLoopVersion(E e) {
		int count = 0;
		if (size == 0)
			return 0;
		else {
			Node<E> tmp = current;
			do {
				if (tmp.element.equals(e))
					count++;
				tmp = tmp.next;
			} while (tmp != current);
			return count;
		}

	}

	int count = 0;
	int i = 0;
	Node<E> tempnode;

	public int NumberOfOccurrencesRecursiveVersion(E e) {
		if (i == 0) {
			count = 0;
			tempnode = current;
		}
		if (size == 0 || tempnode == null || tempnode == current && i != 0) {
			i = 0;
			return count;
		}
		i++;
		tempnode = tempnode.next;
		if (tempnode.element.equals(e)) {
			++count;
			return NumberOfOccurrencesRecursiveVersion(e);
		} else {
			return NumberOfOccurrencesRecursiveVersion(e);
		}
	}

	@Override /** Override iterator() defined in Iterable */
	public java.util.Iterator<E> iterator() {
		return new StackIterator();
	}

	private class StackIterator implements java.util.Iterator<E> {
		private Node<E> actual = current; // Current index
		private boolean done = false;

		@Override
		public boolean hasNext() {
			if (size == 0)
				return false;
			else
				return !done;
		}

		@Override
		public E next() {
			E e = actual.element;
			actual = actual.next;
			if (actual == null)
				done = true;
			return e;
		}

		@Override
		public void remove() {
			Stack.this.pop();
		}
	}

	// This class is only used in LinkedList, so it is private.
	// This class does not need to access any
	// instance members of LinkedList, so it is defined static.
	static class Node<E> {
		E element;
		Node<E> next;

		public Node(E element) {
			this.element = element;
		}
	}
}