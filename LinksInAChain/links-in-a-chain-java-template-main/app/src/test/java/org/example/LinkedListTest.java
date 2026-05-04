package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LinkedListTest {
    @Test void addHeadAddsNodeAsHead() {
        Link gold = new Link("Gold");
        Node node1 = new Node(gold);

        LinkedList linkedList = new LinkedList();
        linkedList.addHead(node1);

        assertEquals(node1, linkedList.getHeadNode());
    }

    @Test void addTailAddsNodeAsTail() {
        Link gold = new Link("Gold");
        Node node1 = new Node(gold);

        Link silver = new Link("Silver");
        Node node2 = new Node(silver);

        LinkedList linkedList = new LinkedList();
        linkedList.addHead(node1);
        linkedList.addTail(node2);

        assertEquals(node2, linkedList.getTailNode());
    }

    @Test void getNode0ReturnsHeadNode() {
        Link gold = new Link("Gold");
        Node node1 = new Node(gold);

        Link silver = new Link("Silver");
        Node node2 = new Node(silver);

        LinkedList linkedList = new LinkedList();
        linkedList.addHead(node1);
        linkedList.addTail(node2);

        assertEquals(node1, linkedList.getNode(0));
    }

    @Test void getNode1ReturnsCorrectNode() {
        Link gold = new Link("Gold");
        Node node1 = new Node(gold);

        Link silver = new Link("Silver");
        Node node2 = new Node(silver);

        Link bronze = new Link("Bronze");
        Node node3 = new Node(bronze);

        LinkedList linkedList = new LinkedList();
        linkedList.addHead(node1);
        linkedList.addTail(node2);
        linkedList.addTail(node3);

        assertEquals(node2, linkedList.getNode(1));
        assertEquals(node3, linkedList.getTailNode()); //Double addTail() calls returns correct tail node (node2 is overwritten correctly).
    }

    @Test void addNode1AddsNodeAtPosition1() {
        Link gold = new Link("Gold");
        Node node1 = new Node(gold);

        Link silver = new Link("Silver");
        Node node2 = new Node(silver);

        Link bronze = new Link("Bronze");
        Node node3 = new Node(bronze);

        LinkedList linkedList = new LinkedList();
        linkedList.addHead(node1);
        linkedList.addTail(node2);
        linkedList.addNode(node3, 1);

        assertEquals(node3, linkedList.getNode(1));
    }
}
