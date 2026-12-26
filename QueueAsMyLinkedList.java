/** First in, first out queue built on MyLinkedList. */
public class QueueAsMyLinkedList<E> {
    private final MyLinkedList<E> theQueue;

    public QueueAsMyLinkedList() {
        theQueue = new MyLinkedList<>();
    }

    public void enqueue(E newElement) {
        theQueue.append(newElement);
    }

    // Adds to the front: used to return a patient when a treatment is undone
    public void addFront(E element) {
        theQueue.prepend(element);
    }

    // Removes and returns the front element, or null if empty
    public E dequeue() {
        return theQueue.removeFirst();
    }

    // Counts by moving elements to a temporary list and back
    public int size() {
        int count = 0;
        MyLinkedList<E> temp = new MyLinkedList<>();
        E element;

        // Move elements to temp while counting
        while ((element = theQueue.removeFirst()) != null) {
            count++;
            temp.append(element);
        }

        // Restore elements back into theQueue
        while ((element = temp.removeFirst()) != null) {
            theQueue.append(element);
        }

        return count;
    }

    public boolean isEmpty() {
        return theQueue.getFirst() == null;
    }

    @Override
    public String toString() {
        return theQueue.toString();
    }
}