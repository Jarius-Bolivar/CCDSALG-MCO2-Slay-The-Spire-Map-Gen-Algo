import java.util.ArrayList;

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

}
