import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph(8,12);
        graph.generateMap();
        graph.generateMapEdges();
        graph.printGraph();
        graph.displayNodes();

        Traversal traversal = new Traversal(graph);
        traversal.runAll(200);
    }
}
