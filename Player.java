import java.util.Date;
import java.util.Random;
import java.util.Scanner;

public class Player extends Entity {

    Scanner input = new Scanner(System.in);
    Random random = new Random(new Date().getTime());

    public Player(int x, int y, String Tag, boolean Destroyable, int score, int HP, int LongJumpCount, int DestructionCount, int SpawnTrapCount) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
        this.score = score;
        this.HP = HP;
        this.LongJumpCount = LongJumpCount;
        this.DestructionCount = DestructionCount;
        this.SpawnTrapCount = SpawnTrapCount;
    }

    private int x;
    private int y;
    private int score;
    private int HP;
    private int LongJumpCount;
    private int DestructionCount;
    private int SpawnTrapCount;
    private String LastTurnAction;
    public static boolean exitTheGame= false;
    public String getLastTurnAction() {
        if (LastTurnAction == null) return "Game has just Started.";
        else return LastTurnAction;
    }

    public void setTag(String Tag) {
        this.Tag = Tag;
    }

    public void setLastTurnAction(String lastTurnAction) {
        LastTurnAction = lastTurnAction;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public int getLongJumpCount() {
        return LongJumpCount;
    }

    public void setLongJumpCount(int longJumpCount) {
        LongJumpCount = longJumpCount;
    }

    public int getDestructionCount() {
        return DestructionCount;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setDestructionCount(int destructionCount) {
        DestructionCount = destructionCount;
    }

    public int getSpawnTrapCount() {
        return SpawnTrapCount;
    }

    public void setSpawnTrapCount(int spawnTrapCount) {
        SpawnTrapCount = spawnTrapCount;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public String getAbilities() {
        return "Destruction: " + getDestructionCount() + " | Long Jump: " + getLongJumpCount() + " | Spawn Trap: " + getSpawnTrapCount();
    }


    //normal move method

    public void Move(Object[][] Gametiles, Player player2, int x, int y, int x2, int y2, int hp, int score) {
        try {
            if (Gametiles[y][x] == null) {
                if (this.toString().equals("PL1") && x == 0 && y == 9) {
                    System.out.println("cannot move to another players starting point ");
                    setLastTurnAction(this + "wanted to move from [" + y + "][" + x + "] to [" + y2 + "][" + x2 + "] but it's not allowed.");
                } else if (this.toString().equals("PL2") && x == 9 && y == 0) {
                    System.out.println("cannot move to another players starting point ");
                    setLastTurnAction(this + "wanted to move from [" + y + "][" + x + "] to [" + y2 + "][" + x2 + "] but it's not allowed.");
                } else {
                    Gametiles[y][x] = this;
                    this.setX(x);
                    this.setY(y);
                    Gametiles[y2][x2] = null;
                    setLastTurnAction(this + " moved from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "].");
                }

            } else if (Gametiles[y][x] instanceof Treasure) {
                this.setScore(score + 10);
                ((Treasure) Gametiles[y][x]).reSpawnTresure(Gametiles);
                Gametiles[y][x] = this;
                Gametiles[y2][x2] = null;
                this.setX(x);
                this.setY(y);
                setLastTurnAction(this + " moved from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] picked up treasure and obtained +10 Scores. ");

            } else if (Gametiles[y][x] instanceof Bomb) {

                if (Gametiles[y][x].toString().equals("MST")) {
                    setScore(score - 5);
                    setHP(hp - 1);
                    Gametiles[y][x] = this;
                    Gametiles[y2][x2] = null;
                    this.setX(x);
                    this.setY(y);
                    setLastTurnAction(this + " moved from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] and hit a mouse trap.");

                } else if (Gametiles[y][x].toString().equals("BMB")) {
                    setScore(score - 10);
                    setHP(hp - 2);
                    Gametiles[y][x] = this;
                    Gametiles[y2][x2] = null;
                    this.setX(x);
                    this.setY(y);
                    setLastTurnAction(this + " moved from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] and hit a bomb trap.");

                } else if (Gametiles[y][x].toString().equals("TNT")) {
                    setScore(score - 15);
                    setHP(hp - 3);
                    Gametiles[y][x] = this;
                    Gametiles[y2][x2] = null;
                    this.setX(x);
                    this.setY(y);
                    setLastTurnAction(this + " moved from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] and hit a TNT trap.");
                }

            } else if (Gametiles[y][x] instanceof Wall) {
                setLastTurnAction(this + "wanted to move from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] but hit a wall.");

            } else if (Gametiles[y][x] instanceof Spin) {
                ((Spin) Gametiles[y][x]).spinCalled(Gametiles, this, player2, x, y, x2, y2);
                String spinedAction = "";
                for (int i = 0; i < Gametiles.length; i++) {
                    for (int j = 0; j < Gametiles[i].length; j++) {
                        if (Gametiles[i][j] instanceof Spin) {
                            spinedAction = ((Spin) Gametiles[i][j]).getSpinedAction();
                        }
                    }
                }
                setLastTurnAction(this + " moved from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] and picked up a spin and " + spinedAction);

            } else if (Gametiles[y][x] instanceof Portal) {
                ((Portal) Gametiles[y][x]).portalCalled(Gametiles, x, y, x2, y2, this, player2);
            } else if (Gametiles[y][x] instanceof Player) {
                System.out.println("cannot move to another players tile");
                setLastTurnAction(this + "wanted to move from [" + y + "][" + x + "] to [" + y2 + "][" + x2 + "] but there another player on that tile.");

            }
        } catch (
                IndexOutOfBoundsException e) {
            System.out.println("cannot move outside gametiles");
            setLastTurnAction(this + "wanted to move from [" + y + "][" + x + "] to outside of the gametiles.");
        }

    }


    //long jump method
    public void longJump(Object[][] Gametiles, Player player, Player player2, int hp, int score, int x, int y, int x2, int y2, int longJumpCount) {
        if (longJumpCount > 0) {
            try {
                if (Gametiles[y][x] instanceof Wall) {
                    setLastTurnAction(this + "wanted to use the long jump ability to go from [" + y + "][" + x + "] to [" + y + "][" + x + "] but hit a wall.");
                } else if (Gametiles[y][x] instanceof Spin) {
                    ((Spin) Gametiles[y][x]).spinCalled(Gametiles, this, player2, x, y, x2, y2);
                    String spinedAction = "";
                    for (int i = 0; i < Gametiles.length; i++) {
                        for (int j = 0; j < Gametiles[i].length; j++) {
                            if (Gametiles[i][j] instanceof Spin) {
                                spinedAction = ((Spin) Gametiles[i][j]).getSpinedAction();
                            }
                        }
                    }
                    setLastTurnAction(this + " long jumped from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] and picked up a spin and " + spinedAction);

                } else if (Gametiles[y][x] instanceof Portal) {
                    ((Portal) Gametiles[y][x]).portalCalled(Gametiles, x, y, x2, y2, this, player2);
                } else if (Gametiles[y][x] instanceof Player) {
                    System.out.println("cannot move to another players tile");
                    setLastTurnAction(this + "wanted to long jump from [" + y + "][" + x + "] to [" + y2 + "][" + x2 + "] but there another player on that tile.");

                } else if (Gametiles[y][x] instanceof Bomb) {
                    String bombType = Gametiles[y][x].toString();
                    switch (bombType) {
                        case "MST":
                            setHP(hp - 1);
                            setScore(getScore() - 5);
                            Gametiles[y][x] = this;
                            player.setX(x);
                            player.setY(y);
                            Gametiles[y2][x2] = null;
                            setLastTurnAction(this + " long jumped from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] by using a long jump and hit a mouse trap. ");
                            break;
                        case "BMB":
                            setHP(hp - 2);
                            setScore(getScore() - 10);
                            Gametiles[y][x] = this;
                            player.setX(x);
                            player.setY(y);
                            Gametiles[y2][x2] = null;
                            setLastTurnAction(this + " long jumped from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] by using a long jump and hit a bomb. ");
                            break;
                        case "TNT":
                            setHP(hp - 3);
                            setScore(getScore() - 15);
                            Gametiles[y][x] = this;
                            player.setX(x);
                            player.setY(y);
                            Gametiles[y2][x2] = null;
                            setLastTurnAction(this + " long jumped from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] by using a long jump and hit a TNT. ");
                            break;
                    }
                } else if (Gametiles[y][x] instanceof Treasure) {
                    ((Treasure) Gametiles[y][x]).reSpawnTresure(Gametiles);
                    player.setY(y);
                    player.setX(x);
                    Gametiles[y][x] = this;
                    Gametiles[y2][x2] = null;
                    setScore(score + 10);
                    setLastTurnAction(this + " long jumped from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "] by using a long jump and picked up treasure and obtained +10 Scores. ");
                } else if (Gametiles[y][x] == null) {

                    if (this.toString().equals("PL1") && x == 0 && y == 9) {
                        System.out.println("cannot move to another players starting point ");
                        setLastTurnAction(this + "wanted to long jump from [" + y + "][" + x + "] to [" + y2 + "][" + x2 + "] but it's not allowed.");
                    } else if (this.toString().equals("PL2") && x == 9 && y == 0) {
                        System.out.println("cannot move to another players starting point ");
                        setLastTurnAction(this + "wanted to long jump from [" + y + "][" + x + "] to [" + y2 + "][" + x2 + "] but it's not allowed.");
                    } else {
                        Gametiles[y][x] = this;
                        this.setX(x);
                        this.setY(y);
                        Gametiles[y2][x2] = null;
                        setLastTurnAction(this + " long jumped from [" + y2 + "][" + x2 + "] to [" + y + "][" + x + "].");
                    }
                }
            } catch (IndexOutOfBoundsException e) {
                System.out.println("cannot do this action to outside of gametiles");
                setLastTurnAction(this + " tried to long jump from [" + y2 + "][" + x2 + "]to [" + y + "][" + x + "] but it's not allowed.");
            }
            player.setLongJumpCount(player.getLongJumpCount() - 1);
        } else {
            System.out.println("you don't have any long jump ability to use. ");
            setLastTurnAction(this + "wanted to use the long jump ability but it had none.");
        }
    }


    // destruction methods
    public void Destruction(Object[][] Gametiles, Player player, int x, int y, int destructionCount) {
        if (destructionCount > 0) {
            try {
                if (Gametiles[y][x] != null) {
                    if (((Entity) Gametiles[y][x]).isDestroyable()) {
                        String entityType = Gametiles[y][x].toString();
                        switch (entityType) {
                            case "MST":
                                Gametiles[y][x] = null;
                                setLastTurnAction(this + " Destroyed a MST on [" + y + "][" + x + "]");
                                break;
                            case "BMB":
                                Gametiles[y][x] = null;
                                setLastTurnAction(this + " Destroyed a BMB on [" + y + "][" + x + "]");
                                break;
                            case "BWL":
                                Gametiles[y][x] = null;
                                setLastTurnAction(this + " Destroyed a BWL on [" + y + "][" + x + "]");
                                break;
                        }
                    } else {
                        System.out.println("This object can't be destroyed.");
                        setLastTurnAction(this + " tried to destroy [" + y + "][" + x + "] but it's not allowed.");
                    }
                } else if (Gametiles[y][x] == null) {
                    System.out.println("This action is not allowed on empty tiles.");
                    setLastTurnAction(this + " tried to destroy [" + y + "][" + x + "] but it's not allowed.");
                }
            } catch (IndexOutOfBoundsException e) {
                System.out.println("cannot do this action to outside of gametiles");
                setLastTurnAction(this + " tried to destroy [" + y + "][" + x + "] but it's not allowed.");
            }
            player.setDestructionCount(player.getDestructionCount() - 1);
        } else {
            System.out.println("you don't have any destruction ability to use. ");
            setLastTurnAction(this + "wanted to use the destruction ability but it had none.");
        }
    }

    //spawn traps method
    public void spawnTraps(Object[][] Gametiles, Player player, int x, int y, int x2, int y2, int spawnTrapsCount) {
        Boolean status = true;
        if (spawnTrapsCount > 0) {
            try {
                if (Gametiles[y][x] == null || Gametiles[y][x] instanceof Player) {

                    if (x == 9) {
                        if (y == 0) {
                            status = false;
                        }
                    } else if (x == 0) {
                        if (y == 9) {
                            status = false;
                        }
                    }

                    if (status) {
                        int randomBomb = random.nextInt(3);
                        if (Gametiles[y][x] instanceof Player) {
                            switch (randomBomb) {
                                case 0:
                                    player.setHP(player.getHP() - 1);
                                    player.setScore(player.getScore() - 5);
                                    setLastTurnAction(this + " spawned a MST on [" + y + "][" + x + "] and hit ." + player.Tag);
                                    if (player.Tag.equals("PL1")) {
                                        player.x = 9;
                                        player.y = 0;
                                        Gametiles[0][9] = player;
                                    } else if (player.Tag.equals("PL2")) {
                                        player.x = 0;
                                        player.y = 9;
                                        Gametiles[9][0] = player;
                                    }
                                    Gametiles[y][x] = null;
                                    break;
                                case 1:
                                    player.setHP(player.getHP() - 2);
                                    player.setScore(player.getScore() - 10);
                                    setLastTurnAction(this + " spawned a BMB on [" + y + "][" + x + "] and hit ." + player.Tag);
                                    if (player.Tag.equals("PL1")) {
                                        player.x = 9;
                                        player.y = 0;
                                        Gametiles[0][9] = player;
                                    } else if (player.Tag.equals("PL2")) {
                                        player.x = 0;
                                        player.y = 9;
                                        Gametiles[9][0] = player;
                                    }
                                    Gametiles[y][x] = null;
                                    break;
                                case 2:
                                    player.setHP(player.getHP() - 3);
                                    player.setScore(player.getScore() - 15);
                                    setLastTurnAction(this + " spawned a TNT on [" + y + "][" + x + "] and hit ." + player.Tag);
                                    if (player.Tag.equals("PL1")) {
                                        player.x = 9;
                                        player.y = 0;
                                        Gametiles[0][9] = player;
                                    } else if (player.Tag.equals("PL2")) {
                                        player.x = 0;
                                        player.y = 9;
                                        Gametiles[9][0] = player;
                                    }
                                    Gametiles[y][x] = null;
                                    break;
                            }
                        } else {
                            switch (randomBomb) {
                                case 0:
                                    Gametiles[y][x] = new Bomb(x, y, "MST", true, 5, 1);
                                    setLastTurnAction(this + " spawned a MST on [" + y + "][" + x + "].");
                                    break;
                                case 1:
                                    Gametiles[y][x] = new Bomb(x, y, "BMB", true, 10, 2);
                                    setLastTurnAction(this + " spawned a BMB on [" + y + "][" + x + "].");
                                    break;
                                case 2:
                                    Gametiles[y][x] = new Bomb(x, y, "TNT", false, 15, 3);
                                    setLastTurnAction(this + " spawned a TNT on [" + y + "][" + x + "].");
                                    break;
                            }
                        }
                    } else {
                        System.out.println("This action is not allowed on tiles that players start their game from.");
                        setLastTurnAction(this + " tried to spawn a trap on [" + y + "][" + x + "] but it's not allowed.");
                    }
                } else if (Gametiles[y][x].toString().equals("BWL") || Gametiles[y][x].toString().equals("UWL") || Gametiles[y][x].toString().equals("TRS") || Gametiles[y][x].toString().equals("SPN") || Gametiles[y][x].toString().equals("PRT") || Gametiles[y][x].toString().equals("MST") || Gametiles[y][x].toString().equals("BMB") || Gametiles[y][x].toString().equals("TNT")) {
                    System.out.println("This action is not allowed on tiles that are full with objects");
                    setLastTurnAction(this + " tried to spawn a trap on [" + y + "][" + x + "] but it's not allowed.");
                }
            } catch (IndexOutOfBoundsException e) {
                System.out.println("cannot do this action to outside of gametiles");
                setLastTurnAction(this + " tried to spawn a trap on [" + y + "][" + x + "] but it's not allowed.");
            }
            setSpawnTrapCount(getSpawnTrapCount() - 1);
        } else {
            System.out.println("you don't have any spawn traps ability to use. ");
            setLastTurnAction(this + "wanted to use the spawn traps ability but it had none.");
        }

    }

    public void play(Object[][] GameTiles, Player player2, Player Player1, Player Player2) {

        while (true) {

            String Choice = input.nextLine();
            Choice = Choice.toLowerCase();
            if (Choice.length() > 2)
                continue;

            switch (Choice) {
                case "a":
                    Move(GameTiles, player2, x - 1, y, x, y, this.getHP(), this.getScore());
                    break;
                case "d":
                    Move(GameTiles, player2, x + 1, y, x, y, this.getHP(), this.getScore());

                    break;
                case "w":
                    Move(GameTiles, player2, x, y - 1, x, y, this.getHP(), this.getScore());

                    break;
                case "s":
                    Move(GameTiles, player2, x, y + 1, x, y, this.getHP(), this.getScore());

                    break;
                case "ad":
                    Destruction(GameTiles, this, (this.x - 1), this.y, getDestructionCount());
                    break;
                case "at":
                    spawnTraps(GameTiles, player2, x - 1, y, x, y, getSpawnTrapCount());
                    break;
                case "aj":
                    longJump(GameTiles, this, player2, this.getHP(), this.getScore(), (this.getX() - 2), this.getY(), this.getX(), this.getY(), this.getLongJumpCount());
                    break;
                case "sd":
                    Destruction(GameTiles, this, this.x, (this.y + 1), getDestructionCount());
                    break;
                case "st":
                    spawnTraps(GameTiles, player2, x, y + 1, x, y, getSpawnTrapCount());
                    break;
                case "sj":
                    longJump(GameTiles, this, player2, this.getHP(), this.getScore(), this.getX(), (this.getY() + 2), this.getX(), this.getY(), this.getLongJumpCount());
                    break;
                case "dd":
                    Destruction(GameTiles, this, (this.x + 1), this.y, getDestructionCount());
                    break;
                case "dt":
                    spawnTraps(GameTiles, player2, x + 1, y, x, y, getSpawnTrapCount());
                    break;
                case "dj":
                    longJump(GameTiles, this, player2, this.getHP(), this.getScore(), (this.getX() + 2), this.getY(), this.getX(), this.getY(), this.getLongJumpCount());
                    break;
                case "wd":
                    Destruction(GameTiles, this, this.x, (this.y - 1), getDestructionCount());
                    break;
                case "wt":
                    spawnTraps(GameTiles, player2, x, y - 1, x, y, getSpawnTrapCount());
                    break;
                case "wj":
                    longJump(GameTiles, this, player2, this.getHP(), this.getScore(), this.getX(), (this.getY() - 2), this.getX(), this.getY(), this.getLongJumpCount());
                    break;
                case "x":
                    exitTheGame = true;
                    break;
                case "l":
                    Main.loadLog();
                    System.out.println("\n Press any character to continue: ");
                    input.nextLine();
                    break;
                default:
                    continue;
            }
            break;
        }

    }
}