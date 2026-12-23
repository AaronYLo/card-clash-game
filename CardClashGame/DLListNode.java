import java.io.Serializable;

public class DLListNode<E> implements Serializable {
    private E data;
    private DLListNode<E> next, previous;

    public DLListNode(E data) {
        this.data = data;
        next = null;
        previous = null;
    }

    public E get() {
        return data;
    }

    public void set(E e) {
        data = e;
    }

    public DLListNode<E> next() {
        return next;
    }

    public DLListNode<E> prev() {
        return previous;
    }

    public void setNext(DLListNode<E> next) {
        this.next = next;
    }

    public void setPrev(DLListNode<E> prev) {
        previous = prev;
    }
}