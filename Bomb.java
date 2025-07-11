
public class Bomb extends Entity{
    int x;
    int y;
    int scoreReduction;
    int HPreduction;

    public Bomb(int x, int y, String Tag, boolean Destroyable, int scoreReduction, int HPreduction) {

        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
        this.scoreReduction = scoreReduction;
        this.HPreduction = HPreduction;
    }
}