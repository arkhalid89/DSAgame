public interface MyStack<E> extends java.lang.Iterable<E> {
	/** Add a new element at the end of this list */

	public void push(E e);

	/** Clear the list */
	public void clear();

	/** Return true if this list contains the element */
	public boolean contains(E e);

	/** Return the element from this list at the specified index */
	public E get(int index);

	/** Return true if this list doesn't contain any elements */
	public boolean isEmpty();

	/**
	 * Remove the first occurrence of the element e from this list. Shift any
	 * subsequent elements to the left. Return true if the element is removed.
	 */
	public void pop();

	public boolean remove(E e);

	/** Return the number of elements in this list */
	public int size();
}
