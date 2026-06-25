package dsa;

import java.util.*;

public class Graph {

    // Unweighted adjacency list (for BFS, DFS)
    private HashMap<String, ArrayList<String>> adjList;

    // Weighted adjacency list (for Dijkstra)
    private HashMap<String, ArrayList<int[]>> weightedAdj; // int[]: [neighborIndex, weight]
    private HashMap<String, Integer> nodeIndex;
    private ArrayList<String> nodeNames;

    public Graph() {
        adjList = new HashMap<>();
        weightedAdj = new HashMap<>();
        nodeIndex = new HashMap<>();
        nodeNames = new ArrayList<>();
    }

    // ==================== UNWEIGHTED GRAPH ====================
    public void addEdge(String from, String to) {
        adjList.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
        adjList.computeIfAbsent(to, k -> new ArrayList<>()).add(from);
    }

    // ==================== BFS ====================
    public ArrayList<String> bfs(String start) {
        ArrayList<String> result = new ArrayList<>();
        if (!adjList.containsKey(start)) return result;

        HashSet<String> visited = new HashSet<>();
        LinkedList<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            result.add(current);

            ArrayList<String> neighbors = adjList.get(current);
            if (neighbors != null) {
                for (String neighbor : neighbors) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        queue.add(neighbor);
                    }
                }
            }
        }
        return result;
    }

    // ==================== DFS ====================
    public ArrayList<String> dfs(String start) {
        ArrayList<String> result = new ArrayList<>();
        if (!adjList.containsKey(start)) return result;
        HashSet<String> visited = new HashSet<>();
        dfsHelper(start, visited, result);
        return result;
    }

    private void dfsHelper(String node, HashSet<String> visited, ArrayList<String> result) {
        visited.add(node);
        result.add(node);

        ArrayList<String> neighbors = adjList.get(node);
        if (neighbors != null) {
            for (String neighbor : neighbors) {
                if (!visited.contains(neighbor))
                    dfsHelper(neighbor, visited, result);
            }
        }
    }

    // ==================== WEIGHTED GRAPH (for Dijkstra) ====================
    public void addWeightedEdge(String from, String to, int weight) {
        if (!nodeIndex.containsKey(from)) {
            nodeIndex.put(from, nodeNames.size());
            nodeNames.add(from);
        }
        if (!nodeIndex.containsKey(to)) {
            nodeIndex.put(to, nodeNames.size());
            nodeNames.add(to);
        }

        int fromIdx = nodeIndex.get(from);
        int toIdx = nodeIndex.get(to);

        weightedAdj.computeIfAbsent(from, k -> new ArrayList<>()).add(new int[]{toIdx, weight});
        weightedAdj.computeIfAbsent(to, k -> new ArrayList<>()).add(new int[]{fromIdx, weight});
    }

    // ==================== DIJKSTRA ====================
    public void dijkstra(String source) {
        if (!nodeIndex.containsKey(source)) {
            System.out.println("  Source node not found: " + source);
            return;
        }

        int n = nodeNames.size();
        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);

        int srcIdx = nodeIndex.get(source);
        dist[srcIdx] = 0;

        // Simple priority queue using array scan
        for (int i = 0; i < n; i++) {
            // Find unvisited node with min distance
            int u = -1;
            for (int v = 0; v < n; v++) {
                if (!visited[v] && (u == -1 || dist[v] < dist[u]))
                    u = v;
            }

            if (dist[u] == Integer.MAX_VALUE) break;
            visited[u] = true;

            String uName = nodeNames.get(u);
            ArrayList<int[]> neighbors = weightedAdj.get(uName);
            if (neighbors != null) {
                for (int[] edge : neighbors) {
                    int v = edge[0];
                    int w = edge[1];
                    if (dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                        prev[v] = u;
                    }
                }
            }
        }

        // Print results
        System.out.println("\n  === Shortest Paths from \"" + source + "\" ===");
        for (int i = 0; i < n; i++) {
            if (i != srcIdx) {
                System.out.print("  " + source + " -> " + nodeNames.get(i) + " : ");
                if (dist[i] == Integer.MAX_VALUE) {
                    System.out.println("unreachable");
                } else {
                    System.out.print("distance=" + dist[i] + "  path: ");
                    printPath(prev, i);
                    System.out.println();
                }
            }
        }
    }

    public void printPath(int[] prev, int target) {
        ArrayList<String> path = new ArrayList<>();
        int current = target;
        while (current != -1) {
            path.add(nodeNames.get(current));
            current = prev[current];
        }
        Collections.reverse(path);
        System.out.print(String.join(" -> ", path));
    }

    // ==================== DISPLAY ====================
    public void displayGraph() {
        System.out.println("\n  === Knowledge Graph (Connections) ===");
        for (Map.Entry<String, ArrayList<String>> entry : adjList.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    public boolean hasNode(String node) {
        return adjList.containsKey(node);
    }

    public ArrayList<String> getNeighbors(String node) {
        return adjList.getOrDefault(node, new ArrayList<>());
    }
}
