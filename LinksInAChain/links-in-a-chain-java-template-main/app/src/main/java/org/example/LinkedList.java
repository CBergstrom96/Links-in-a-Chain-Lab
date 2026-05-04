package org.example;

public class LinkedList {
    
    private Node headNode;
    private Node tailNode;
    private int size;

    public LinkedList() {
        this.headNode = null;
        this.tailNode = null;
    }

    public void addTail(Node node) {
        if (headNode == null) { //Fires if brand new linked list
            headNode = node;
            tailNode = node;
        } else {
            tailNode.setNextNode(node); //Sets parameter node as tail
            tailNode = node;
        }
        size++;
    }

    public void addHead(Node node) {
        if (headNode == null) { //Fires if brand new linked list
            headNode = node;
            tailNode = node;
        } else {
            node.setNextNode(headNode); //Sets parameter node as head
            headNode = node;
        }
        size++;
    }

    public void addNode(Node newNode, int index) {
        if (index == 0) {
            addHead(newNode);
        } else if (index >= size) {
            addTail(newNode);
        } else {
            Node oldNode = headNode;                               //Start at the head
            for (int i = 0; i < index - 1; i++) {                  //Index - 1 grabs the node that needs an insertion after it
                oldNode = oldNode.getNextNode();                   //After the loop, oldNode now equals the node directly before the insertion point
            }                                                      //Insert the new node by doing:
            newNode.setNextNode(oldNode.getNextNode());            //New node points to the position after the insertion point (old node's old next node)
            oldNode.setNextNode(newNode);                          //Old node points to the new node
            size++;
        }
    }

    public Node getHeadNode() {
        return headNode;
    }

    public Node getTailNode() {
        return tailNode;
    }

    public Node getNode(int index) {
        if (index < 0 || index >= size) return null; //Probably should have thrown an error here but null makes my testing easier.
        Node currentNode = headNode;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.getNextNode();
        }
        return currentNode;
    }
}
