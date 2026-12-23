import java.util.Iterator;
import java.io.Serializable;

public class DLList<E> implements Iterable<E>, Serializable {
    private DLListNode<E> head, tail;
    private int size;

    public DLList() {
        head = new DLListNode<>(null);
        tail = new DLListNode<>(null);
        head.setNext(tail);
        tail.setPrev(head);
        size = 0;
    }

    public boolean add(E e) {
        DLListNode<E> node = new DLListNode<>(e);
        node.setPrev(tail.prev());
        node.setNext(tail);
        tail.prev().setNext(node);
        tail.setPrev(node);
        size++;
        return true;
    }

    public void add(int index, E e) {
        DLListNode<E> node = getNode(index);
        DLListNode<E> newNode = new DLListNode<>(e);
        newNode.setPrev(node.prev());
        newNode.setNext(node);
        node.prev().setNext(newNode);
        node.setPrev(newNode);
        size++;
    }

    public int indexOf(E data) {
        int counter = 0;
        DLListNode<E> current = head.next();
        for (int i = 0; i < size; i++) {
            if (current.get().equals(data)) {
                return i;
            } else {
                current = current.next();
                counter++;
            }
        }
        return -1;
    }

    public E get(int index) {
        return getNode(index).get();
    }

    public E remove(int index) {
        DLListNode<E> node = getNode(index);
        node.prev().setNext(node.next());
        node.next().setPrev(node.prev());
        size--;
        return node.get();
    }

    public boolean remove(Object o) {
        DLListNode<E> loop = head;
        while (loop.next().get() != null) {
            loop = loop.next();
            if (loop.get().equals(o)) {
                loop.prev().setNext(loop.next());
                loop.next().setPrev(loop.prev());
                size--;
                return true;
            }
        }
        return false;
    }

    public E set(int index, E e) {
        DLListNode<E> replace = getNode(index);
        E replaced = replace.get();
        replace.set(e);
        return replaced;
    }

    public int size() {
        return size;
    }

    public void clear() {
        head.setNext(tail);
        tail.setPrev(head);
        size = 0;
    }

    private DLListNode<E> getNode(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        DLListNode<E> loop;
        if (index > size / 2) {
            loop = tail;
            for (int i = size - 1; i >= index; i--) {
                loop = loop.prev();
            }
        } else {
            loop = head;
            for (int i = 0; i <= index; i++) {
                loop = loop.next();
            }
        }
        return loop;
    }

    @Override
    public String toString() {
        String s = "[";
        DLListNode<E> current = head;
        while (current.next().get() != null) {
            current = current.next();
            s += current.get();
            if (current.next().get() != null) {
                s += ", ";
            }
        }
        s += "]";
        return s;
    }

    @Override
    public Iterator<E> iterator() {
        Iterator<E> it = new Iterator<>() {
            DLListNode<E> current = head;

            @Override
            public boolean hasNext() {
                return current.next().next() != null;
            }

            @Override
            public E next() {
                E data = current.next().get();
                current = current.next();
                return data;
            }
        };
        return it;
    }
}