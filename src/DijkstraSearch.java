import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private Map<V, Double> distances = new HashMap<>();

    public DijkstraSearch(WeightedGraph<V> graph, V source) {
        super(source);
        dijkstra(graph, source);
    }

    private void dijkstra(WeightedGraph<V> graph, V start) {
        PriorityQueue<V> pq = new PriorityQueue<>(
                Comparator.comparingDouble(v -> distances.getOrDefault(v, Double.MAX_VALUE))
        );

        for (V v : graph.getVertices().keySet()) {
            distances.put(v, Double.MAX_VALUE);
        }
        distances.put(start, 0.0);
        marked.add(start);
        pq.add(start);

        while (!pq.isEmpty()) {
            V current = pq.poll();
            for (Map.Entry<Vertex<V>, Double> entry : graph.getVertex(current).getAdjacentVertices().entrySet()) {
                V neighborData = entry.getKey().getData();
                double newDist = distances.get(current) + entry.getValue();
                if (newDist < distances.getOrDefault(neighborData, Double.MAX_VALUE)) {
                    distances.put(neighborData, newDist);
                    edgeTo.put(neighborData, current);
                    marked.add(neighborData);
                    pq.add(neighborData);
                }
            }
        }
    }
}