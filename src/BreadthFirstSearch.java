import java.util.*;

public class BreadthFirstSearch<V> extends Search<V> {

    public BreadthFirstSearch(UnWeightedGraph<V> graph, V source) {
        super(source);
        bfs(graph, source);
    }

    private void bfs(UnWeightedGraph<V> graph, V start) {
        Queue<V> queue = new LinkedList<>();
        marked.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            V current = queue.poll();
            for (Vertex<V> neighbor : graph.getVertex(current).getAdjacentVertices().keySet()) {
                V neighborData = neighbor.getData();
                if (!marked.contains(neighborData)) {
                    marked.add(neighborData);
                    edgeTo.put(neighborData, current);
                    queue.add(neighborData);
                }
            }
        }
    }
}