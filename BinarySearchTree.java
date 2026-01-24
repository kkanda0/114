//KK
import java.util.Vector;
import java.util.Iterator;

public class BinarySearchTree<E extends Comparable<? super E>> extends BinaryTree<E> {
    private Vector<E> IOList;
    
    private void IOtraverse(Node<E> currNode) {
        if (currNode != null) {
            IOtraverse(currNode.left);
            IOList.add(currNode.data);
            IOtraverse(currNode.right);
        }
    }

    private Node<E> findInOrderPredecessor(Node<E> currNode) {
        Node<E> prevNode = currNode.left;
        while (prevNode.right != null) {
            prevNode = prevNode.right;
        }
        return prevNode;
    }

    public void insert(E data){
        Node<E> nodeNew = new Node<E>(data);
        root = insert(root, nodeNew);
    }
        private Node<E> insert(Node<E> currNode, Node<E> newNode){ 
            
            if (currNode == null){
                currNode = newNode;
            }
            else if (newNode.data.compareTo(currNode.data) > 0){
                currNode.right = insert(currNode.right, newNode);
            }
            else if (newNode.data.compareTo(currNode.data) <= 0){
                currNode.left = insert(currNode.left, newNode);
            }
            return currNode;
        }
    
    public Iterator<E> iterator() {
        IOList = new Vector<E>();
        IOtraverse(root);
        return IOList.iterator();
    }
    
    public void remove(E data){
        root = remove(root, data);
    }
        private Node<E> remove(Node<E> currNode, E target){
            if (currNode == null){
                return null;
            }
            if (currNode.data.compareTo(target) == 0){
                if (currNode.left == null){
                    currNode = currNode.right;
                }
                else if (currNode.right == null){
                    currNode = currNode.left;
                }
                else {
                    Node<E> predNode = findInOrderPredecessor(currNode); 
                    currNode.data = predNode.data;     
                    currNode.left = remove(currNode.left, predNode.data);
                }
            }           
            else if (target.compareTo(currNode.data) > 0){
                currNode.right = remove(currNode.right, target);
            }
            else if (target.compareTo(currNode.data) < 0){
                currNode.left = remove(currNode.left, target);
            }
            return currNode;
        }
    
    public boolean search(E data){
        Node<E> target = new Node<E>(data);
        return search(root, target);
    }
        private boolean search(Node<E> currNode, Node<E> target){
            if (currNode == null){
                return false;
            }
            if (target.data.compareTo(currNode.data) > 0){
                return search(currNode.right, target);
            }
            else if (target.data.compareTo(currNode.data) < 0){
                return search(currNode.left, target);
            }
            return true; 
        }

    public int heightTree() {
        return heightTree(root);
    }
        private int heightTree(Node<E> currNode) {
            if (currNode == null) {
                return 0;
            }
            int heightRight = heightTree(currNode.right) + 1;
            int heightLeft = heightTree(currNode.left) + 1;
            if (heightLeft > heightRight) {
                return heightLeft;
            } 
            else {
                return heightRight;
            }
        }
}
