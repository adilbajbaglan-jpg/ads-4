import java.util.*;

public class DijkstraAlgorithm {

    static class Edge {
        String target;
        int weight;

        Edge(String target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    static class Node implements Comparable<Node> {
        String name;
        int distance;

        Node(String name, int distance) {
            this.name = name;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    public static void findShortestPath(Map<String, List<Edge>> graph, String source, String destination) {
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        PriorityQueue<Node> queue = new PriorityQueue<>();

        for (String vertex : graph.keySet()) {
            distances.put(vertex, Integer.MAX_VALUE);
        }
        distances.put(source, 0);
        queue.add(new Node(source, 0));

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            String u = current.name;

            if (u.equals(destination)) {
                break;
            }

            if (current.distance > distances.get(u)) continue;

            for (Edge edge : graph.getOrDefault(u, new ArrayList<>())) {
                String v = edge.target;
                int weight = edge.weight;
                int distanceThroughU = distances.get(u) + weight;

                if (distanceThroughU < distances.get(v)) {
                    distances.put(v, distanceThroughU);
                    previous.put(v, u);
                    queue.add(new Node(v, distanceThroughU));
                }
            }
        }

        List<String> path = new ArrayList<>();
        String step = destination;
        
        if (distances.get(destination) == Integer.MAX_VALUE) {
            System.out.println("No path found to destination.");
            return;
        }

        while (step != null) {
            path.add(step);
            step = previous.get(step);
        }
        Collections.reverse(path);

        System.out.println("Shortest path from " + source + " to " + destination + ":");
        System.out.println(String.join(" -> ", path));
        System.out.println("Total distance: " + distances.get(destination));
    }

    public static void main(String[] args) {
        Map<String, List<Edge>> graph = new HashMap<>();

        String[] cities = {"Glasgow", "Stirling", "Edinburgh", "Perth", "Dundee"};
        for (String city : cities) {
            graph.put(city, new ArrayList<>());
        }

        graph.get("Glasgow").add(new Edge("Stirling", 50));
        graph.get("Glasgow").add(new Edge("Edinburgh", 70));
        
        graph.get("Stirling").add(new Edge("Glasgow", 50));
        graph.get("Stirling").add(new Edge("Edinburgh", 50));
        graph.get("Stirling").add(new Edge("Perth", 40));
        
        graph.get("Edinburgh").add(new Edge("Glasgow", 70));
        graph.get("Edinburgh").add(new Edge("Stirling", 50));
        graph.get("Edinburgh").add(new Edge("Perth", 100));
        
        graph.get("Perth").add(new Edge("Stirling", 40));
        graph.get("Perth").add(new Edge("Edinburgh", 100));
        graph.get("Perth").add(new Edge("Dundee", 60));
        
        graph.get("Dundee").add(new Edge("Perth", 60));

        findShortestPath(graph, "Edinburgh", "Dundee");
    }
}