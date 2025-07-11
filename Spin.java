import java.util.Date;
import java.util.Random;

public class Spin extends Entity {
    int x;
    int y;

    private String spinedAction;

    public String getSpinedAction() {
        return spinedAction;
    }

    public void setSpinedAction(String spinedAction) {
        this.spinedAction = spinedAction;
    }

    Random random = new Random(new Date().getTime());

    public Spin(int x, int y, String Tag, boolean Destroyable, String spinedAction) {
        super(Tag, Destroyable);
        this.spinedAction = spinedAction;
        this.x = x;
        this.y = y;
    }


    //x va y vase spin hastan va x3 va y3 vase player
    public void spinCalled(Object[][] Gametiles, Player player1, Player player2, int x, int y, int x3, int y3) {

        int[] bombs = new int[3];
        spincalledLable:
        while (true) {

            int randomSpin = random.nextInt(5);


            switch (randomSpin) {
                //return player itself to beginning point
                case 0:
                    if (player1.toString().equals("PL1")) {
                        spinedAction = "player itself  returned to the  beginning point.";
                        setSpinedAction(spinedAction);
                        ((Spin) Gametiles[y][x]).reSpawnSpin(Gametiles, x, y);
                        if (player1.getX() == 9 && player1.getY() == 0) {
                            player1.setY(0);
                            player1.setX(9);
                            Gametiles[0][9] = player1;
                        } else {
                            player1.setY(0);
                            player1.setX(9);
                            Gametiles[0][9] = player1;
                            Gametiles[y3][x3] = null;
                        }
                    } else if (player1.toString().equals("PL2")) {
                        spinedAction = "player itself  returned to the beginning point.";
                        setSpinedAction(spinedAction);
                        ((Spin) Gametiles[y][x]).reSpawnSpin(Gametiles, x, y);
                        if (player1.getX() == 0 && player1.getY() == 9) {
                            player1.setY(9);
                            player1.setX(0);
                            Gametiles[9][0] = player1;
                        } else {
                            player1.setY(9);
                            player1.setX(0);
                            Gametiles[9][0] = player1;
                            Gametiles[y3][x3] = null;
                        }
                    }
                    break spincalledLable;

                //return opponent player to beginning point
                case 1:
                    if (player1.toString().equals("PL1")) {
                        spinedAction = "opponent player returned to the beginning point.";
                        setSpinedAction(spinedAction);
                        ((Spin) Gametiles[y][x]).reSpawnSpin(Gametiles, x, y);
                        Gametiles[y][x] = player1;
                        player1.setX(x);
                        player1.setY(y);
                        Gametiles[y3][x3] = null;
                        if (player2.getX() == 0 && player2.getY() == 9) {
                            Gametiles[9][0] = player2;
                            player2.setX(0);
                            player2.setY(9);
                        } else {
                            Gametiles[9][0] = player2;
                            Gametiles[player2.getY()][player2.getX()] = null;
                            player2.setX(0);
                            player2.setY(9);
                        }
                    } else if (player1.toString().equals("PL2")) {
                        spinedAction = "opponent player returned to the beginning point.";
                        setSpinedAction(spinedAction);
                        ((Spin) Gametiles[y][x]).reSpawnSpin(Gametiles, x, y);
                        player1.setX(x);
                        player1.setY(y);
                        Gametiles[y][x] = player1;
                        Gametiles[y3][x3] = null;
                        if (player2.getX() == 9 && player2.getY() == 0) {
                            Gametiles[0][9] = player2;
                            player2.setX(9);
                            player2.setY(0);
                        } else {
                            Gametiles[0][9] = player2;
                            Gametiles[player2.getY()][player2.getX()] = null;
                            player2.setX(9);
                            player2.setY(0);
                        }
                    }
                    break spincalledLable;

                // one bonus ability
                case 2:
                    int randomAbility = random.nextInt(3);
                    switch (randomAbility) {
                        // destruction
                        case 0:

                            int destruction = player1.getDestructionCount();
                            destruction++;
                            player1.setDestructionCount(destruction);
                            spinedAction = " one destruction ability gained.";
                            setSpinedAction(spinedAction);
                            break;
                        // long jump
                        case 1:
                            int longJump = player1.getLongJumpCount();
                            longJump++;
                            player1.setLongJumpCount(longJump);
                            spinedAction = " one long jump ability gained.";
                            setSpinedAction(spinedAction);
                            break;
                        // spawn traps
                        case 2:
                            int spawnTraps = player1.getSpawnTrapCount();
                            spawnTraps++;
                            player1.setSpawnTrapCount(spawnTraps);
                            spinedAction = " one spawn traps ability gained.";
                            setSpinedAction(spinedAction);
                            break;
                    }
                    ((Spin) Gametiles[y][x]).reSpawnSpin(Gametiles, x, y);
                    player1.setX(x);
                    player1.setY(y);
                    Gametiles[y][x] = player1;
                    Gametiles[y3][x3] = null;
                    break spincalledLable;

                // producing 3 random TNTs
                case 3:
                    int TNTtraps = 0;
                    while (TNTtraps < 3) {
                        int randomx = random.nextInt(10);
                        int randomy = random.nextInt(10);
                        if (randomy != 0 && randomx != 9) {
                            if (randomy != 9 && randomx != 0) {
                                if (Gametiles[randomy][randomx] == null) {
                                    Gametiles[randomy][randomx] = new Bomb(randomx, randomy, "TNT", false, 15, 3);
                                    bombs[TNTtraps] = randomy * 10 + randomx;
                                    TNTtraps++;
                                }
                            }
                        }
                    }
                    spinedAction = " three traps spawned.";
                    for (int i = 0; i < 3; i++) {
                        int yy = bombs[i] / 10;
                        int xx = bombs[i] % 10;
                        spinedAction += (i + 1) + ") [" + yy + "][" + xx + "] ";
                    }
                    setSpinedAction(spinedAction);
                    ((Spin) Gametiles[y][x]).reSpawnSpin(Gametiles, x, y);
                    player1.setX(x);
                    player1.setY(y);
                    Gametiles[y3][x3] = null;
                    Gametiles[y][x] = player1;
                    break spincalledLable;

                // destroying 3 random TNTs
                case 4:
                    int bombcounts = 0;
                    for (int i = 0; i < Gametiles.length; i++) {
                        for (int j = 0; j < Gametiles[i].length; j++) {
                            if (Gametiles[i][j] instanceof Bomb) {
                                bombcounts++;
                            }
                        }
                    }
                    if (bombcounts >= 3) {
                        int trapsDestroied = 0;
                        while (trapsDestroied < 3) {
                            int randomx = random.nextInt(10);
                            int randomy = random.nextInt(10);
                            if (Gametiles[randomy][randomx] instanceof Bomb) {
                                Gametiles[randomy][randomx] = null;
                                bombs[trapsDestroied] = randomy * 10 + randomx;
                                trapsDestroied++;
                            }

                        }
                        spinedAction = " three traps destroyed.";
                        for (int i = 0; i < 3; i++) {
                            int yy = bombs[i] / 10;
                            int xx = bombs[i] % 10;
                            spinedAction += (i + 1) + ") [" + yy + "][" + xx + "] ";
                        }
                        setSpinedAction(spinedAction);
                        ((Spin) Gametiles[y][x]).reSpawnSpin(Gametiles, x, y);
                        player1.setX(x);
                        player1.setY(y);
                        Gametiles[y][x] = player1;
                        Gametiles[y3][x3] = null;
                        break spincalledLable;
                    }
            }
        }
    }

    public void reSpawnSpin(Object[][] Gametiles, int spinx, int spiny) {

        while (true) {
            int randomx = random.nextInt(10);
            int randomy = random.nextInt(10);
            if (randomx == 0 && randomy == 9) {
                continue;
            } else if (randomx == 9 && randomy == 0) {
                continue;
            } else if (Gametiles[randomy][randomx] == null) {
                Gametiles[randomy][randomx] = this;
                Gametiles[y][x] = null;
                this.x = randomx;
                this.y = randomy;
                break;
            }
        }

    }
}