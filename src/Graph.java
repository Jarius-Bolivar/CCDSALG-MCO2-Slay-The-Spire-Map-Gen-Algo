import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ThreadLocalRandom;

public class Graph {

    ArrayList<Node> nodes;
    Node[][] map;

    Graph(int row, int col)
    {
        nodes = new ArrayList<>();
        map = new Node[row][col];
    }

    public void addNode(Node node)
    {
        int row = node.getRowPos();
        int col = node.getColPos();
        nodes.add(node);
        map[row][col] = node;
    }

    public void addEdge(Node src, Node dest)
    {
        if(!(checkEdge(src,dest))) src.setNeighbor(dest);
    }

    public boolean checkEdge(Node src, Node dest)
    {
        ArrayList<Node> neighbors = src.getNeighbors();
        return neighbors.contains(dest);
    }

    public void printGraph()
    {
        for(int i = 0; i < map.length; i++)
        {
            for(int j = 0; j < map[i].length; j++)
            {
                if(map[i][j] != null)
                    System.out.print(map[i][j].getType().getSymbol() + " ");
                else
                    System.out.print("." + " ");
            }
            System.out.println();
        }
    }

    public void generateMap()
    {
        int row = map.length;
        int col = map[0].length;

        for(int i = 0; i < row; i++)
        {
            int numNodes;
            if(i == 0 || i == row-1)
                numNodes = ThreadLocalRandom.current().nextInt(3,6);
            else
                numNodes = ThreadLocalRandom.current().nextInt(1,13);

            ArrayList<Integer> shuffledList = new ArrayList<>();
            for(int k = 0; k < col; k++)
                shuffledList.add(k);
            Collections.shuffle(shuffledList);

            for(int j = 0; j < numNodes; j++)
            {
                int nodePosition = shuffledList.get(j);
                NodeType type;
                if(i == 0)
                    type = NodeType.ENEMY;
                else if(i == row-1)
                    type = NodeType.REST;
                else
                    type = NodeType.randomNode();

                this.addNode(new Node(i,nodePosition,type));
            }
        }
    }

}
