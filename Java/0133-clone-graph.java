/*
 *
 * DFS
 *
 * Time complexity: O(V + E)
 * Space complexity: O(V)
 */
class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }

        Map<Node, Node> originalToClone = new HashMap<>();

        return clone(node, originalToClone);
    }

    private Node clone(Node node, Map<Node, Node> originalToClone) {
        Node existingClone = originalToClone.get(node);
        if (existingClone != null) {
            return existingClone;
        }

        Node clonedNode = new Node(node.val);
        originalToClone.put(node, clonedNode);

        for (Node neighbor : node.neighbors) {
            Node clonedNeighbor = clone(neighbor, originalToClone);
            clonedNode.neighbors.add(clonedNeighbor);
        }

        return clonedNode;
    }
}