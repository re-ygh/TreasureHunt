import java.util.Date;
import java.util.Random;

public class Treasure extends Entity {

    int x;
    int y;

    Random random = new Random(new Date().getTime());

    public Treasure(int x, int y, String Tag, boolean Destroyable) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
    }

    public void reSpawnTresure(Object[][] Gametiles) {

        while (true) {
            int randomx = random.nextInt(10);
            int randomy = random.nextInt(10);
            if (randomx == 0 && randomy == 9){
                continue;
            }
            if (randomx == 9 && randomy == 0){
                continue;
            }
            if (Gametiles[randomy][randomx] == null) {
                Gametiles[randomy][randomx] = new Treasure(randomx, randomy, "TRS", false);
                Gametiles[x][y] = null;
                this.x = randomx;
                this.y = randomy;
                break;
            }
        }

    }

}