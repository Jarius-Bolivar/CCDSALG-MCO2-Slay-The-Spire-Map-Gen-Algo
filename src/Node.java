import java.util.ArrayList;

public class Node {

    NodeType type;
    int rowPos;
    int colPos;
    ArrayList<Node> neighbors;

    Node(int rowPos, int colPos, NodeType type)
    {
        this.type = type;
        this.rowPos = rowPos;
        this.colPos = colPos;
        this.neighbors = new ArrayList<>();
    }

    public int getRowPos() {return rowPos;}
    public int getColPos() {return colPos;}
    public NodeType getType() {return type;}
    public ArrayList<Node> getNeighbors() {return neighbors;}



    public void setType(NodeType type) {this.type = type;}
    public void setRowPos(int rowPos) {this.rowPos = rowPos;}
    public void setColPos(int colPos) {this.colPos = colPos;}
    public void setNeighbor(Node neighbor) {neighbors.add(neighbor);}

}
