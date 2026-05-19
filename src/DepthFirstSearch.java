import java.util.*;

public class DepthFirstSearch<V> extends Search<V> {

    public DepthFirstSearch(UnWeightedGraph<V> graph, V source) {
        super(source);
        dfs(graph, source);
    }

    private void dfs(UnWeightedGraph<V> graph, V current) {
        marked.add(current);
        for (Vertex<V> neighbor : graph.getVertex(current).getAdjacentVertices().keySet()) {
            V neighborData = neighbor.getData();
            if (!marked.contains(neighborData)) {
                edgeTo.put(neighborData, current);
                dfs(graph, neighborData);
            }
        }
    }
}