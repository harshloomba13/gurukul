/*
Clone Graph

Problem: Given a reference of a node in a connected undirected graph, return a
deep copy (clone) of the graph.

Each node contains a value (int) and a list of neighbors (List[Node]).
*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Node {
    int val;
    List<Node> neighbors;

    Node(int val) {
        this.val = val;
        this.neighbors = new ArrayList<>();
    }
}

public class CloneGraph {
    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        return dfs(node, new HashMap<>());
    }

    private Node dfs(Node node, Map<Node, Node> clones) {
        Node seen = clones.get(node);
        if (seen != null) {
            return seen;
        }

        Node copy = new Node(node.val);
        clones.put(node, copy);
        for (Node neighbor : node.neighbors) {
            copy.neighbors.add(dfs(neighbor, clones));
        }
        return copy;
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        a.neighbors.add(b);
        b.neighbors.add(a);

        Node copy = new CloneGraph().cloneGraph(a);
        System.out.println(copy.val);
        System.out.println(copy.neighbors.get(0).val);
        System.out.println(copy.neighbors.get(0).neighbors.get(0) == copy);
    }
}
