import java.util.*;

public class GraphSearch {
    
    private Map<String, List<String>> adjVertices;

    public GraphSearch() {
        this.adjVertices = new LinkedHashMap<>();
    }

    public void addVertex(String label, List<String> edges) {
        adjVertices.put(label, edges);
    }

    public void dfs(String startLabel) {
        Set<String> visited = new LinkedHashSet<>();
        System.out.print("DFS Order: ");
        dfsRecursive(startLabel, visited);
        System.out.println();
    }

    private void dfsRecursive(String current, Set<String> visited) {
        visited.add(current);
        System.out.print(current + " ");
        for (String neighbor : adjVertices.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    public void bfs(String startLabel) {
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();
        
        visited.add(startLabel);
        queue.add(startLabel);
        
        System.out.print("BFS Order: ");
        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + " ");
            
            for (String neighbor : adjVertices.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        GraphSearch graph = new GraphSearch();
        
        graph.addVertex("A", Arrays.asList("C", "B", "D"));
        graph.addVertex("B", Arrays.asList("A", "C", "E", "G"));
        graph.addVertex("C", Arrays.asList("A", "B", "D"));
        graph.addVertex("D", Arrays.asList("C", "A"));
        graph.addVertex("E", Arrays.asList("G", "F", "B"));
        graph.addVertex("F", Arrays.asList("G", "E"));
        graph.addVertex("G", Arrays.asList("F", "B"));

        graph.dfs("A");
        graph.bfs("A");
    }
}