import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

public class Portal extends Entity {

    int x;
    int y;
    Random random = new Random(new Date().getTime());

    public Portal(int x, int y, String Tag, boolean Destroyable) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
    }

    public void portalCalled(Object[][] Gametiles, int x, int y, int x2, int y2, Player player1, Player player2) {

        ArrayList<int[]> emptyTiles = new ArrayList<>();
        for (int i = 0; i < Gametiles.length; i++) {
            for (int j = 0; j < Gametiles[i].length; j++) {
                if (Gametiles[j][i] instanceof Portal) {
                    if (i != x && j != y) {
                        for (int z = -1; z < 2; z++) {
                            for (int q = -1; q < 2; q++) {
                                if (j + z >= 0 && j + z < Gametiles[i].length && i + q >= 0 && i + q < Gametiles.length) {
                                    if (player1.toString().equals("PL1")) {
                                        if (Gametiles[9][0] != player2) {
                                            Nulls newNull1 = new Nulls(0, 9, "nul");
                                            Gametiles[9][0] = newNull1;
                                            if (Gametiles[j + z][i + q] instanceof Bomb || Gametiles[j + z][i + q] instanceof Treasure || Gametiles[j + z][i + q] instanceof Spin) {
                                                emptyTiles.add(new int[]{j + z, i + q});
                                            } else if (Gametiles[j + z][i + q] == null) {
                                                emptyTiles.add(new int[]{j + z, i + q});
                                            }
                                            Gametiles[9][0] = null;
                                        } else {
                                            if (Gametiles[j + z][i + q] instanceof Bomb || Gametiles[j + z][i + q] instanceof Treasure || Gametiles[j + z][i + q] instanceof Spin) {
                                                emptyTiles.add(new int[]{j + z, i + q});
                                            } else if (Gametiles[j + z][i + q] == null) {
                                                emptyTiles.add(new int[]{j + z, i + q});
                                            }
                                        }
                                    } else {
                                        if (Gametiles[0][9] != player2) {
                                            Nulls newNull2 = new Nulls(9, 0, "nul");
                                            Gametiles[0][9] = newNull2;
                                            if (Gametiles[j + z][i + q] instanceof Bomb || Gametiles[j + z][i + q] instanceof Treasure || Gametiles[j + z][i + q] instanceof Spin) {
                                                emptyTiles.add(new int[]{j + z, i + q});
                                            } else if (Gametiles[j + z][i + q] == null) {
                                                emptyTiles.add(new int[]{j + z, i + q});
                                            }
                                            Gametiles[0][9] = null;
                                        } else {
                                            if (Gametiles[j + z][i + q] instanceof Bomb || Gametiles[j + z][i + q] instanceof Treasure || Gametiles[j + z][i + q] instanceof Spin) {
                                                emptyTiles.add(new int[]{j + z, i + q});
                                            } else if (Gametiles[j + z][i + q] == null) {
                                                emptyTiles.add(new int[]{j + z, i + q});
                                            }
                                        }
                                    }
                                }

                            }
                        }
                    }
                    break;
                }
            }
        }
        if (emptyTiles.isEmpty()) {
            System.out.println("there was no empty room on the sides of the other portal.");
            if (x - x2 == 1 || x - x2 == -1 || y - y2 == -1 || y - y2 == 1) {
                player1.setLastTurnAction(player1.Tag + " wanted to move to a portal but the portal was surrounded by walls.");
            } else {
                player1.setLastTurnAction(player1.Tag + " wanted to long jump to a portal but the portal was surrounded by walls.");
            }
        } else {
            int randomIndex = random.nextInt(emptyTiles.size());
            int[] randomTile = emptyTiles.get(randomIndex);
            if (Gametiles[randomTile[0]][randomTile[1]] == null) {
                if (x - x2 == 1 || x - x2 == -1 || y - y2 == -1 || y - y2 == 1) {
                    player1.setLastTurnAction(player1.Tag + " Moved from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "]");
                } else {
                    player1.setLastTurnAction(player1.Tag + " long jumped from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "]");
                }
                player1.setY(randomTile[0]);
                player1.setX(randomTile[1]);
                Gametiles[randomTile[0]][randomTile[1]] = player1;
                Gametiles[y2][x2] = null;

            } else if (Gametiles[randomTile[0]][randomTile[1]].toString().equals("TRS")) {
                player1.setScore(player1.getScore() + 10);
                ((Treasure) Gametiles[randomTile[0]][randomTile[1]]).reSpawnTresure(Gametiles);
                if (x - x2 == 1 || x - x2 == -1 || y - y2 == -1 || y - y2 == 1) {
                    player1.setLastTurnAction(player1.Tag + " moved from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] picked up treasure and obtained +10 Scores");
                } else {
                    player1.setLastTurnAction(player1.Tag + " long jumped from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] picked up treasure and obtained +10 Scores");
                }
                player1.setY(randomTile[0]);
                player1.setX(randomTile[1]);
                Gametiles[randomTile[0]][randomTile[1]] = player1;
                Gametiles[y2][x2] = null;

            } else if (Gametiles[randomTile[0]][randomTile[1]].toString().equals("SPN")) {
                String spinedAction = "";
                ((Spin) Gametiles[randomTile[0]][randomTile[1]]).spinCalled(Gametiles, player1, player2, randomTile[1], randomTile[0], x, y);
                for (int i = 0; i < Gametiles.length; i++) {
                    for (int j = 0; j < Gametiles[i].length; j++) {
                        if (Gametiles[j][i] instanceof Spin) {
                            spinedAction = ((Spin) Gametiles[j][i]).getSpinedAction();
                        }
                    }
                }
                if (player1.Tag.equals("PL1")) {
                    if (player1.getX() != 9 && player1.getY() != 0) {
                        if (x - x2 == 1 || x - x2 == -1 || y - y2 == -1 || y - y2 == 1) {
                            player1.setLastTurnAction(player1.Tag + " moved from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] and picked up a spin and " + spinedAction);
                        } else {
                            player1.setLastTurnAction(player1.Tag + " long jumped from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] and picked up a spin and " + spinedAction);
                        }
                        player1.setY(randomTile[0]);
                        player1.setX(randomTile[1]);
                        Gametiles[randomTile[0]][randomTile[1]] = player1;
                    }
                } else if (player1.Tag.equals("PL2")) {
                    if (player1.getX() != 0 && player1.getY() != 9) {
                        if (x - x2 == 1 || x - x2 == -1 || y - y2 == -1 || y - y2 == 1) {
                            player1.setLastTurnAction(player1.Tag + " moved from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] and picked up a spin and " + spinedAction);
                        } else {
                            player1.setLastTurnAction(player1.Tag + " long jumped from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] and picked up a spin and " + spinedAction);
                        }
                        player1.setY(randomTile[0]);
                        player1.setX(randomTile[1]);
                        Gametiles[randomTile[0]][randomTile[1]] = player1;
                    }
                }
                Gametiles[y2][x2] = null;

            } else if (Gametiles[randomTile[0]][randomTile[1]].toString().equals("MST")) {
                player1.setHP(player1.getHP() - 1);
                player1.setScore(player1.getScore() - 5);
                if (x - x2 == 1 || x - x2 == -1 || y - y2 == -1 || y - y2 == 1) {
                    player1.setLastTurnAction(player1.Tag + " moved from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] and hit a mouse trap.");
                } else {
                    player1.setLastTurnAction(player1.Tag + " long jumped from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] and hit a mouse trap.");
                }
                player1.setY(randomTile[0]);
                player1.setX(randomTile[1]);
                Gametiles[randomTile[0]][randomTile[1]] = player1;
                Gametiles[y2][x2] = null;

            } else if (Gametiles[randomTile[0]][randomTile[1]].toString().equals("BMB")) {
                player1.setHP(player1.getHP() - 2);
                player1.setScore(player1.getScore() - 10);
                if (x - x2 == 1 || x - x2 == -1 || y - y2 == -1 || y - y2 == 1) {
                    player1.setLastTurnAction(player1.Tag + " moved from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] and hit a bomb.");
                } else {
                    player1.setLastTurnAction(player1.Tag + " long jumped from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] and hit a bomb.");
                }
                player1.setY(randomTile[0]);
                player1.setX(randomTile[1]);
                Gametiles[randomTile[0]][randomTile[1]] = player1;
                Gametiles[y2][x2] = null;

            } else if (Gametiles[randomTile[0]][randomTile[1]].toString().equals("TNT")) {
                player1.setHP(player1.getHP() - 3);
                player1.setScore(player1.getScore() - 15);
                if (x - x2 == 1 || x - x2 == -1 || y - y2 == -1 || y - y2 == 1) {
                    player1.setLastTurnAction(player1.Tag + " moved from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] and hit a TNT.");
                } else {
                    player1.setLastTurnAction(player1.Tag + " long jumped from [" + player1.getY() + "][" + player1.getX() + "] to a portal on [" + y + "][" + x + "] and landed on [" + randomTile[0] + "][" + randomTile[1] + "] and hit a TNT.");
                }
                player1.setY(randomTile[0]);
                player1.setX(randomTile[1]);
                Gametiles[randomTile[0]][randomTile[1]] = player1;
                Gametiles[y2][x2] = null;
            }
        }

    }
}