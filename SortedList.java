/*
Karan Kanda
CS114-004
Student ID: 31685367
*/ 

import java.util.Iterator;

public class SortedList<E extends Comparable<? super E>> extends List<E> {

    public void insert(E data) {
        Node<E> nodeNew = new Node<E>(data);
        head = insertR(head, nodeNew);
    }
    private Node<E> insertR(Node<E> currPos, Node<E> nodeNew) {
        if (currPos == null) {
            return nodeNew;
        } else if (nodeNew.data.compareTo(currPos.data) < 0) {
            nodeNew.next = currPos;
            return nodeNew;
        }
        currPos.next = insertR(currPos.next, nodeNew);
        return currPos;
    }

    public Iterator<E> iterator() {
        return new Iterator<E>() {
            public boolean hasNext() {
                return currPos != null;
            }

            public E next() {
                E currData = currPos.data;
                currPos = currPos.next;
                return currData;
            }

            private Node<E> currPos = head;
        };
    }

    public void remove(E data) {
        Node<E> nodeNew = new Node<E>(data);
        head = removeR(head, nodeNew);
    }
    private Node<E> removeR(Node<E> currPos, Node<E> nodeNew) {
        if (currPos == null) {
            return currPos;
        } else if (nodeNew.data.compareTo(currPos.data) == 0) {
            return currPos.next;
        }
        currPos.next = removeR(currPos.next, nodeNew);
        return currPos;
    }

    public E retrieve(int index) {
        return retrieveR(head, index, 0);
    }
    private E retrieveR(Node<E> currPos, int index, int pos) {
        if (index < 0 || currPos == null) {
            return null;
        }
        if (pos == index) {
            return currPos.data;
        }
        ++pos;
        return retrieveR(currPos.next, index, pos);
    }

    public boolean search(E data) {
        Node<E> nodeNew = new Node<E>(data);
        return searchR(head, nodeNew);
    }
    private boolean searchR(Node<E> currPos, Node<E> nodeNew) {
        if (currPos == null) {
            return false;
        }
        if (nodeNew.data.compareTo(currPos.data) == 0) {
            return true;
        }
        return searchR(currPos.next, nodeNew);
    }
}