public class Wall extends Entity {
    int x;
    int y;

    public Wall(int x, int y, String Tag, boolean Destroyable) {

        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
    }

}