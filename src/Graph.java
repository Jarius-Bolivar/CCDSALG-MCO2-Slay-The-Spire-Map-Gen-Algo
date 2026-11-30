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
        boolean typeFlag =checkType(srcType,destType);

        return distanceFlag && rowFlag && typeFlag;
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

}
