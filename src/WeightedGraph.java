import java.util.HashMap;
import java.util.Map;

public class WeightedGraph<V> {
    private boolean directed;
    private Map<V, Vertex<V>> vertices = new HashMap<>();

    public WeightedGraph(boolean directed) {
        this.directed = directed;
    }

    private Vertex<V> getOrCreate(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
        return vertices.get(data);
    }

    public void addEdge(V sourceData, V destData, double weight) {
        Vertex<V> source = getOrCreate(sourceData);
        Vertex<V> dest = getOrCreate(destData);
        source.addAdjacentVertex(dest, weight);
        if (!directed) {
            dest.addAdjacentVertex(source, weight);
        }
    }

    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }

    public Map<V, Vertex<V>> getVertices() {
        return vertices;
    }
}