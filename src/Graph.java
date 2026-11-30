import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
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

    public boolean validEdge(Node src, Node dest)
    {
        int srcRow = src.getRowPos();
        int srcCol = src.getColPos();
        int destRow = dest.getRowPos();
        int destCol = dest.getColPos();
        NodeType srcType = src.getType();
        NodeType destType = dest.getType();

        boolean distanceFlag = checkColDistance(srcCol,destCol);
        boolean rowFlag = checkRowDistance(srcRow,destRow);
        boolean typeFlag = checkType(srcType,destType);
        boolean intersectionFlag = !(checkRowforIntersection(src,dest));

        return distanceFlag && rowFlag && typeFlag && intersectionFlag;
    }

    public boolean checkRowforIntersection(Node src, Node dest)
    {
        int srcRow = src.getRowPos();
        boolean rowFlag = false;

        for(int i = 0; i < map[srcRow].length; i++)
        {
            if (map[srcRow][i] != null)
            {
                ArrayList<Node> neighbors = map[srcRow][i].getNeighbors();
                for(Node neighbor : neighbors)
                {
                    int colA1 = map[srcRow][i].getColPos();
                    int colA2  = neighbor.getColPos();
                    int colB1 = src.getColPos();
                    int colB2  = dest.getColPos();

                    rowFlag = checkIntersection(colA1,colA2,colB1,colB2);
                    if(rowFlag) return rowFlag;
                }
            }
        }
        return rowFlag;
    }

    public boolean checkIntersection(int colA1, int colA2, int colB1, int colB2)
    {
        int col1Diff = colB1 - colA1;
        int col2Diff = colB2 - colA2;

        if(col1Diff < 0 && col2Diff > 0)
            return true;
        if(col1Diff > 0 && col2Diff < 0)
            return true;

        return false;
    }

    public boolean checkColDistance(int srcCol, int destCol)
    {
        boolean result = false;
        int colDiff = Math.abs(srcCol - destCol);

        if(colDiff <= 2 && colDiff >= 0)
            result = true;

        return result;
    }
    public boolean checkRowDistance(int srcRow, int destRow)
    {
        boolean result = true;
        int rowDiff = (destRow - srcRow);

        if(rowDiff != 1)
            result = false;

        return result;
    }

    public boolean checkType(NodeType srcType, NodeType destType)
    {
        boolean result = true;
        switch(srcType)
        {
            case ENEMY: break;
            case MYSTERY: break;
            case TREASURE:
                if(destType == NodeType.TREASURE)
                    result = false; break;
            case REST:
                if(destType == NodeType.REST)
                    result = false; break;
            case MERCHANT:
                if(destType == NodeType.MERCHANT)
                    result = false; break;
            default: break;
        }

        return result;
    }

    public void printGraph()
    {
        System.out.println("Map Layout");
        System.out.println("X = Enemy, ? = Mystery, T = Treasure, R = Rest, M = Merchant");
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
        System.out.println();
    }

    public void generateMap()
    {
        int row = map.length;
        int col = map[0].length;

        ArrayList<Integer> prevColList = new ArrayList<>();
        ArrayList<Integer> posList = new ArrayList<>();
        Set<Integer> possiblePos = new HashSet<>();

        for(int i = 0; i < row; i++)
        {
            int numNodes;
            int numNodeCap = 13;
            ArrayList<Integer> shuffledList = new ArrayList<>();

            for(int k = 0; k < col; k++)
                shuffledList.add(k);
            Collections.shuffle(shuffledList);

            if(i != 0)
            {
                for(Integer prevCol : prevColList)
                {
                    for(int k = prevCol-2; k < prevCol+3; k++)
                    {
                        if(k >= 0 && k < col)
                            possiblePos.add(k);
                    }
                }
                posList.addAll(possiblePos);
                Collections.shuffle(posList);
                numNodeCap = posList.size() + 1;
            }
            prevColList.clear();

            if(i == 0 )
                numNodes = ThreadLocalRandom.current().nextInt(3,6);
            else if(i == row-1)
                numNodes = ThreadLocalRandom.current().nextInt(3,Math.min(numNodeCap,6));
            else
                numNodes = ThreadLocalRandom.current().nextInt(1,numNodeCap);



            for(int j = 0; j < numNodes; j++)
            {
                int nodePosition;
                if(i != 0)
                {
                    nodePosition = posList.get(j);
                    prevColList.add(posList.get(j));
                }
                else
                {
                    nodePosition = shuffledList.get(j);
                    prevColList.add(shuffledList.get(j));
                }
                NodeType type;
                if(i == 0)
                    type = NodeType.ENEMY;
                else if(i == row-1)
                    type = NodeType.REST;
                else if(i == row-2)
                {
                    do {
                        type = NodeType.randomNode();
                    }while(type == NodeType.REST);
                }

                else
                    type = NodeType.randomNode();

                this.addNode(new Node(i,nodePosition,type));
            }
            possiblePos.clear();
            posList.clear();
        }
    }

    public void generateMapEdges()
    {
        int rowLength = map.length - 1;
        int colLength = map[0].length;

        //goes through each row
        for(int i = 0; i < rowLength; i++)
        {
            //goes through each column in each row
            for(int j = 0; j < colLength; j++)
            {
                //gets current node
                Node src = map[i][j];
                //checks if node is not null
                if (src != null)
                {
                    //if node is not null loop through the next row layers column
                    for(int k = 0; k < map[i+1].length; k++)
                    {
                        //gets columns on this row
                        Node dest = map[i+1][k];
                        //if column is not null check if it is a valid candidate
                        //if valid add it as an edge
                        if (dest != null)
                            if(validEdge(src, dest))
                                this.addEdge(src, dest);

                    }

                }

            }
        }
    }

    public void displayNodes()
    {
        int nodeCount = 1;
        for(Node node : this.nodes)
        {
            System.out.print("Node " + nodeCount + ": (" + node.getRowPos() + "-" + node.getColPos() + ") ");
            System.out.print("Node Neighbours: ");
            ArrayList<Node> neighbors = node.getNeighbors();
            for(Node neighbor : neighbors)
            {
                System.out.print("(" + neighbor.getRowPos() + "-" + neighbor.getColPos() + ") ");
            }
            System.out.println();
            nodeCount++;
        }
        System.out.println();
    }

}
