import java.util.HashMap;
import java.util.Map;

public class UnWeightedGraph<V> {
    private boolean directed;
    private Map<V, Vertex<V>> vertices = new HashMap<>();

    public UnWeightedGraph(boolean directed) {
        this.directed = directed;
    }

    private Vertex<V> getOrCreate(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
        return vertices.get(data);
    }

    public void addEdge(V sourceData, V destData) {
        Vertex<V> source = getOrCreate(sourceData);
        Vertex<V> dest = getOrCreate(destData);
        source.addAdjacentVertex(dest, 1.0);
        if (!directed) {
            dest.addAdjacentVertex(source, 1.0);
        }
    }

    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }

    public Map<V, Vertex<V>> getVertices() {
        return vertices;
    }
}