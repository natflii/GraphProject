package graph;

import collections.*;

public class Graph<V> {
    private static class Vertex<V> {
        V value;
        CustomList<Edge<V>> edges;

        public Vertex(V value) {
            this.value = value;
            this.edges = new CustomLinkedList<>();
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Vertex<?> vertex = (Vertex<?>) obj;
            return value.equals(vertex.value);
        }

        @Override
        public int hashCode() {
            return value.hashCode();
        }

        @Override
        public String toString() {
            return value.toString();
        }
    }

    private static class Edge<V> {
        Vertex<V> from;
        Vertex<V> to;
        int weight;

        public Edge(Vertex<V> from, Vertex<V> to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    private CustomMap<V, Vertex<V>> vertices;
    private boolean directed;

    public Graph(boolean directed) {
        this.directed = directed;
        this.vertices = new CustomMap<>();
    }

    public Graph() {
        this(false);
    }

    public void addVertex(V v) {
        if (v == null) {
            throw new IllegalArgumentException("Vertex cannot be null");
        }
        if (!vertices.containsKey(v)) {
            vertices.put(v, new Vertex<>(v));
        }
    }

    public void addEdge(V from, V to, int weight) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Vertices cannot be null");
        }
        if (weight < 0) {
            throw new IllegalArgumentException("Weight cannot be negative");
        }

        Vertex<V> fromVertex = vertices.get(from);
        Vertex<V> toVertex = vertices.get(to);

        if (fromVertex == null) {
            throw new IllegalArgumentException("Vertex " + from + " does not exist");
        }
        if (toVertex == null) {
            throw new IllegalArgumentException("Vertex " + to + " does not exist");
        }

        // проверка существует ли уже ребро
        for (int i = 0; i < fromVertex.edges.size(); i++) {
            Edge<V> edge = fromVertex.edges.get(i);
            if (edge.to.equals(toVertex)) {
                edge.weight = weight;
                return;
            }
        }

        fromVertex.edges.add(new Edge<>(fromVertex, toVertex, weight));

        if (!directed) {
            // для неориентированного графа добавляем обратное ребро
            toVertex.edges.add(new Edge<>(toVertex, fromVertex, weight));
        }
    }

    public void removeVertex(V v) {
        Vertex<V> vertexToRemove = vertices.get(v);
        if (vertexToRemove == null) return;

        // удаляем все рёбра, указывающие на эту вершину
        CustomList<Vertex<V>> allVertices = vertices.values();
        for (int i = 0; i < allVertices.size(); i++) {
            Vertex<V> vertex = allVertices.get(i);
            CustomList<Edge<V>> edgesToRemove = new CustomLinkedList<>();

            for (int j = 0; j < vertex.edges.size(); j++) {
                Edge<V> edge = vertex.edges.get(j);
                if (edge.to.equals(vertexToRemove)) {
                    edgesToRemove.add(edge);
                }
            }

            for (int j = 0; j < edgesToRemove.size(); j++) {
                vertex.edges.remove(edgesToRemove.get(j));
            }
        }

        vertices.remove(v);
    }

    public void removeEdge(V from, V to) {
        Vertex<V> fromVertex = vertices.get(from);
        Vertex<V> toVertex = vertices.get(to);

        if (fromVertex == null || toVertex == null) return;


        for (int i = 0; i < fromVertex.edges.size(); i++) {
            Edge<V> edge = fromVertex.edges.get(i);
            if (edge.to.equals(toVertex)) {
                fromVertex.edges.remove(i);
                break;
            }
        }

        if (!directed) {
            // для неориентированного графа удаляем обратное ребро
            for (int i = 0; i < toVertex.edges.size(); i++) {
                Edge<V> edge = toVertex.edges.get(i);
                if (edge.to.equals(fromVertex)) {
                    toVertex.edges.remove(i);
                    break;
                }
            }
        }
    }

    public CustomList<V> getAdjacent(V v) {
        Vertex<V> vertex = vertices.get(v);
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex " + v + " does not exist");
        }

        CustomList<V> adjacent = new CustomArrayList<>();
        for (int i = 0; i < vertex.edges.size(); i++) {
            adjacent.add(vertex.edges.get(i).to.value);
        }
        return adjacent;
    }

    public void dfs(V start) {
        Vertex<V> startVertex = vertices.get(start);
        if (startVertex == null) {
            throw new IllegalArgumentException("Start vertex " + start + " does not exist");
        }

        CustomSet<Vertex<V>> visited = new CustomHashSet<>();
        System.out.print("DFS from " + start + ": ");
        dfsRecursive(startVertex, visited);
        System.out.println();
    }

    private void dfsRecursive(Vertex<V> current, CustomSet<Vertex<V>> visited) {
        visited.add(current);
        System.out.print(current.value + " ");

        for (int i = 0; i < current.edges.size(); i++) {
            Vertex<V> neighbor = current.edges.get(i).to;
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    public void bfs(V start) {
        Vertex<V> startVertex = vertices.get(start);
        if (startVertex == null) {
            throw new IllegalArgumentException("Start vertex " + start + " does not exist");
        }

        CustomSet<Vertex<V>> visited = new CustomHashSet<>();
        CustomQueue<Vertex<V>> queue = new CustomArrayQueue<>();

        System.out.print("BFS from " + start + ": ");
        visited.add(startVertex);
        queue.enqueue(startVertex);

        while (!queue.isEmpty()) {
            Vertex<V> current = queue.dequeue();
            System.out.print(current.value + " ");

            for (int i = 0; i < current.edges.size(); i++) {
                Vertex<V> neighbor = current.edges.get(i).to;
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.enqueue(neighbor);
                }
            }
        }
        System.out.println();
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getEdgeCount() {
        int count = 0;
        CustomList<Vertex<V>> allVertices = vertices.values();
        for (int i = 0; i < allVertices.size(); i++) {
            count += allVertices.get(i).edges.size();
        }
        return directed ? count : count / 2;
    }

    public boolean containsVertex(V v) {
        return vertices.containsKey(v);
    }

    public boolean hasEdge(V from, V to) {
        Vertex<V> fromVertex = vertices.get(from);
        Vertex<V> toVertex = vertices.get(to);

        if (fromVertex == null || toVertex == null) return false;

        for (int i = 0; i < fromVertex.edges.size(); i++) {
            if (fromVertex.edges.get(i).to.equals(toVertex)) {
                return true;
            }
        }
        return false;
    }
}
