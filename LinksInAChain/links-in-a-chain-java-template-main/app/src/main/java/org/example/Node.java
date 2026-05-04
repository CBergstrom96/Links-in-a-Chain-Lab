package org.example;

public class Node {

    private Link link;
    private Node nextNode;

    public Node(Link link) {
        this.link = link;
        this.nextNode = null;
    }

    public Node getNextNode() {
        return nextNode;
    }

    public void setNextNode(Node nextNode) {
        this.nextNode = nextNode;
    }

    public Link getLink() {
        return link;
    }
}
