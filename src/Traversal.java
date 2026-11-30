import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Traversal {

    public enum Objective {
        TREASURE(NodeType.TREASURE, true),
        MYSTERY(NodeType.MYSTERY, true),
        SAFEST(NodeType.ENEMY, false),
        DANGEROUS(NodeType.ENEMY, true);

        NodeType target;
        boolean maximize;

        Objective(NodeType target, boolean maximize) {
            this.target = target;
            this.maximize = maximize;
        }
    }

    public static class Result {
        public String algorithm;
        public Objective objective;
        public List<Node> path;
        public int count;
        public long runtimeNanos;

        Result(String algorithm, Objective objective,
               List<Node> path, int count, long runtimeNanos) {

            this.algorithm = algorithm;
            this.objective = objective;
            this.path = path;
            this.count = count;
            this.runtimeNanos = runtimeNanos;
        }

        public double runtimeMillis() {
            return runtimeNanos / 1000000.0;
        }

        public String toString() {
            String result = algorithm + " | " + objective + "\n";

            if (path == null) {
                result += "No complete route found.\n";
            } else {
                result += "Route: ";

                for (int i = 0; i < path.size(); i++) {
                    Node n = path.get(i);

                    result += n.getType().getSymbol()
                            + "(" + n.getRowPos()
                            + "," + n.getColPos() + ")";

                    if (i < path.size() - 1) {
                        result += " -> ";
                    }
                }

                result += "\nCount: " + count + "\n";
            }

            result += "Runtime: " + runtimeMillis() + " ms\n";

            return result;
        }
    }

    private Graph graph;
    private int lastRow;

    public Traversal(Graph graph) {
        this.graph = graph;
        this.lastRow = graph.map.length - 1;
    }

    public Result runDFS(Objective obj) {
        long start = System.nanoTime();

        List<Node> bestPath = new ArrayList<>();
        int[] bestCount = {-1};

        List<Node> currentPath = new ArrayList<>();

        for (Node node : startNodes()) {
            dfs(node, obj, currentPath, 0, bestPath, bestCount);
        }

        long time = System.nanoTime() - start;

        return new Result("DFS", obj, bestPath.isEmpty() ? null : bestPath,
                          bestCount[0], time);
    }

    private void dfs(Node node, Objective obj,
                     List<Node> currentPath, int count,
                     List<Node> bestPath, int[] bestCount) {

        currentPath.add(node);

        if (node.getType() == obj.target) {
            count++;
        }

        if (node.getRowPos() == lastRow) {

            boolean better = bestPath.isEmpty();

            if (!better) {
                if (obj.maximize && count > bestCount[0]) {
                    better = true;
                }

                if (!obj.maximize && count < bestCount[0]) {
                    better = true;
                }
            }

            if (better) {
                bestPath.clear();
                bestPath.addAll(currentPath);
                bestCount[0] = count;
            }

        } else {
            for (Node next : node.getNeighbors()) {
                dfs(next, obj, currentPath, count,
                    bestPath, bestCount);
            }
        }

        currentPath.remove(currentPath.size() - 1);
    }

    public Result runBFS(Objective obj) {
        long start = System.nanoTime();

        List<Node> bestPath = null;
        int bestCount = -1;

        Queue<List<Node>> queue = new LinkedList<>();

        for (Node node : startNodes()) {
            List<Node> path = new ArrayList<>();
            path.add(node);
            queue.add(path);
        }

        while (!queue.isEmpty()) {

            List<Node> path = queue.poll();

            Node current = path.get(path.size() - 1);

            if (current.getRowPos() == lastRow) {

                int count = countNodes(path, obj.target);

                boolean better = bestPath == null;

                if (!better) {
                    if (obj.maximize && count > bestCount) {
                        better = true;
                    }

                    if (!obj.maximize && count < bestCount) {
                        better = true;
                    }
                }

                if (better) {
                    bestPath = path;
                    bestCount = count;
                }

            } else {
                for (Node next : current.getNeighbors()) {

                    List<Node> newPath = new ArrayList<>(path);
                    newPath.add(next);

                    queue.add(newPath);
                }
            }
        }

        long time = System.nanoTime() - start;

        return new Result("BFS", obj, bestPath, bestCount, time);
    }

    private int countNodes(List<Node> path, NodeType target) {
        int count = 0;

        for (Node node : path) {
            if (node.getType() == target) {
                count++;
            }
        }

        return count;
    }

    private List<Node> startNodes() {
        List<Node> starts = new ArrayList<>();

        for (Node node : graph.map[0]) {
            if (node != null) {
                starts.add(node);
            }
        }

        return starts;
    }

    public List<Result> runAll(int runs) {
        List<Result> results = new ArrayList<>();

        for (Objective obj : Objective.values()) {

            Result dfs = runDFS(obj);
            Result bfs = runBFS(obj);

            results.add(dfs);
            results.add(bfs);

            System.out.println(dfs);
            System.out.println(bfs);
        }

        return results;
    }
}
