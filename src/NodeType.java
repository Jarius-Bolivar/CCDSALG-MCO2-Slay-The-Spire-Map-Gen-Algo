import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public enum NodeType {

    ENEMY(40, 'X'),
    MYSTERY(25, '?'),
    TREASURE(15, 'T'),
    REST(15, 'R'),
    MERCHANT(5, 'M');

    private final int weightedChance;
    private final char symbol;
    NodeType(int weightedChance, char symbol) {
        this.weightedChance = weightedChance;
        this.symbol = symbol;

    }

    public static NodeType randomNode()
    {
        int totalWeight = 0;
        for (NodeType nodeType : values())
        {
            totalWeight += nodeType.weightedChance;
        }

        int randRoll = ThreadLocalRandom.current().nextInt(totalWeight);
        for (NodeType nodeType : values())
        {
            if (randRoll < nodeType.weightedChance)
            {
                return nodeType;
            }
            randRoll -= nodeType.weightedChance;
        }

        return ENEMY;
    }

    public char getSymbol() {return symbol;}
}
