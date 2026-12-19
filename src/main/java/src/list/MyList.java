package src.list;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyList<E> extends AbstractList<E> {
    private int size;
    private Node head;

    private class Node {
        private E value;
        private Node next;

        private Node(E value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private class MyListIterator implements Iterator {
        private Node current;


        public MyListIterator() {
            current = MyList.this.head;
        }

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            E valueToReturn = current.value;

            current = current.next;

            return valueToReturn;
        }
    }

    public MyList() {
        size = 0;
        head = null;
    }

    @Override
    public E get(int index) {
        rangeCheck(index);

        int i = 0;
        Node current = head;
        while (i < index) {
            current = current.next;
            i++;
        }

        return current.value;
    }

    @Override
    public E set(int index, E element) {
        rangeCheck(index);

        int i = 0;
        Node current = head;
        while (i < index) {
            current = current.next;
            i++;
        }

        E prevValue = current.value;

        current.value = element;

        return prevValue;
    }

    @Override
    public void add(int index, E element) {
        rangeCheckForAdd(index);

        if (index == 0) {
            addFirst(element);

            return;
        }

        int i = 0;
        Node current = head;
        while (i < index - 1) {
            current = current.next;
            i++;
        }

        Node oldNext = current.next;
        Node newNode = new Node(element, oldNext);
        current.next = newNode;

        size++;
    }

    @Override
    public void addFirst(E value) {
        head = new Node(value, head);
        size++;
    }


    @Override
    public boolean remove(Object value) {
        if (head == null) {
            return false;
        }


        if (head.value.equals(value)) {
            head = head.next;
            size--;
            return true;
        }

        Node current = head;

        while (current.next != null) {
            if (current.next.value.equals(value)) {
                current.next = current.next.next;
                size--;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    @Override
    public E remove(int index) {
        rangeCheck(index);

        if (index == 0) {
            E removedValue = head.value;

            head = head.next;

            size--;

            return removedValue;
        }

        int i = 0;
        Node current = head;
        while (i < index - 1) {
            current = current.next;
            i++;
        }

        Node oldNext = current.next;

        current.next = oldNext.next;

        size--;

        return oldNext.value;
    }

    @Override
    public boolean contains(Object value) {
        Node current = head;

        while (current != null) {
            if (current.value.equals(value)) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<E> iterator() {
        return new MyListIterator();
    }

    private void rangeCheck(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
        }
    }

    private void rangeCheckForAdd(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
        }
    }

    private String outOfBoundsMsg(int index) {
        return "Index: " + index + ", Size: " + size();
    }

}