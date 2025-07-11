
import java.io.*;
import java.util.*;


public class Main implements Gameboard {

    Random random = new Random(new Date().getTime());


    public static final String WHITE_BACKGROUND = "\033[0;107m";
    public static final String YELLOW = "\033[0;93m";
    public static final String RESET = "\u001B[0m";
    public static final String BLACK = "\033[1;90m";
    public static final String RED = "\033[0;91m";
    public static final String GREEN = "\033[0;92m";
    public static final String BLUE = "\033[0;94m";
    public static final String PURPLE = "\033[0;95m";

    static int Turn = 1;
    public static boolean gameLoaded = false;


    public static void main(String[] args) {

        new Main();
    }

    Main() {

        // Spawn Players
        Player Player1;
        Player Player2;

        Player1 = new

                Player(9, 0, "PL1", false, 0, 5, 6, 3, 3);


        Player2 = new

                Player(0, 9, "PL2", false, 0, 5, 6, 3, 3);

        boolean Gameover = false;
        homeMenu:
        while (true) {
            try {
                System.out.println("1) start a new game\n2) load the last played game\n3) load the last played game's log\n4) exit");
                Scanner input = new Scanner(System.in);
                int choice = input.nextInt();
                input.nextLine();
                switch (choice) {
                    case 1:
                        deleteLogsFile();
                        Gametiles[9][0] = Player2;
                        Gametiles[0][9] = Player1;
                        break homeMenu;
                    case 2:
                        loadGame(Gametiles);
                        for (int i = 0; i < Gametiles.length; i++) {
                            for (int j = 0; j < Gametiles[i].length; j++) {
                                if (Gametiles[i][j] instanceof Portal) {
                                    gameLoaded = true;
                                    Turn=loadPlayers(Player1, Player2, Turn);
                                    break homeMenu;
                                }
                            }
                        }
                        continue ;
                    case 3:
                        loadLog();
                        System.out.println("\n-------------------------");
                        continue;
                    case 4:
                        System.exit(0);
                    default:
                        System.out.println("invalid entry.please try again.");
                }

            } catch (
                    InputMismatchException e) {
                System.out.println("invalid entry.please try again.");
            }
        }


        if (!(gameLoaded)) {
            // Spawn treasure
            while (true) {
                int randomx = random.nextInt(10);
                int randomy = random.nextInt(10);
                if (Gametiles[randomy][randomx] == null) {
                    Gametiles[randomy][randomx] = new Treasure(randomx, randomy, "TRS", false);
                    break;
                }
            }


            //spawn spin
            while (true) {
                int randomx = random.nextInt(10);
                int randomy = random.nextInt(10);
                if (Gametiles[randomy][randomx] == null) {
                    Gametiles[randomy][randomx] = new Spin(randomx, randomy, "SPN", false, "");
                    break;
                }
            }


            //spawn portals
            while (true) {
                int randomx = random.nextInt(10);
                int randomy = random.nextInt(10);
                if (Gametiles[randomy][randomx] == null) {
                    Gametiles[randomy][randomx] = new Portal(randomx, randomy, "PRT", false);
                    while (true) {
                        int randomx2 = random.nextInt(10);
                        int randomy2 = random.nextInt(10);
                        if (Gametiles[randomy2][randomx2] == null) {
                            if (randomx2 != randomx && randomy2 != randomy) {
                                if (randomx2 - randomx < -4 || randomx2 - randomx > 4) {
                                    if (randomy2 - randomy < -4 || randomy2 - randomy > 4) {
                                        Gametiles[randomy2][randomx2] = new Portal(randomx, randomy, "PRT", false);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
            }


            // Spawn Traps
            int MSTtraps = 0;
            int BMBtraps = 0;
            int TNTtraps = 0;

            //MST traps spawn
            while (MSTtraps < 10) {
                int randomx = random.nextInt(10);
                int randomy = random.nextInt(10);
                if (Gametiles[randomy][randomx] == null) {
                    Gametiles[randomy][randomx] = new Bomb(randomx, randomy, "MST", true, 5, 1);
                    MSTtraps++;
                }
            }

            //BMB traps spawn
            while (BMBtraps < 10) {
                int randomx = random.nextInt(10);
                int randomy = random.nextInt(10);
                if (Gametiles[randomy][randomx] == null) {
                    Gametiles[randomy][randomx] = new Bomb(randomx, randomy, "BMB", true, 10, 2);
                    BMBtraps++;
                }
            }

            //TNT traps spawn
            while (TNTtraps < 10) {
                int randomx = random.nextInt(10);
                int randomy = random.nextInt(10);
                if (Gametiles[randomy][randomx] == null) {
                    Gametiles[randomy][randomx] = new Bomb(randomx, randomy, "TNT", false, 15, 3);
                    TNTtraps++;
                }
            }


            // Spawn Breakable Walls
            int BWLnumber = 0;
            while (BWLnumber < 10) {
                int randomx = random.nextInt(10);
                int randomy = random.nextInt(10);
                if (Gametiles[randomy][randomx] == null) {
                    Gametiles[randomy][randomx] = new Wall(randomx, randomy, "BWL", true);
                    BWLnumber++;
                }
            }

            // Spawn Unbreakable Walls
            int UWLnumber = 0;
            while (UWLnumber < 10) {
                int randomx = random.nextInt(10);
                int randomy = random.nextInt(10);
                if (Gametiles[randomy][randomx] == null) {
                    Gametiles[randomy][randomx] = new Wall(randomx, randomy, "UWL", false);
                    UWLnumber++;
                }
            }

        }

        while (!Gameover) {

            if (Turn % 2 == 1) { // PL1 turn

                System.out.println(Player2.getLastTurnAction());
                print(Player1, Player1, Player2);
                Player1.play(Gametiles, Player2, Player1, Player2);
                if (!(Player.exitTheGame)) {
                    saveLog(Player1.getLastTurnAction(), Turn);
                }
                savePlayers(Player1, Player2, Turn);
                Turn++;

            } else if (Turn % 2 == 0) { // PL2 Turn

                System.out.println(Player1.getLastTurnAction());
                print(Player2, Player1, Player2);
                Player2.play(Gametiles, Player1, Player1, Player2);
                if (!(Player.exitTheGame)) {
                    saveLog(Player2.getLastTurnAction(), Turn);
                }
                savePlayers(Player1, Player2, Turn);
                Turn++;
            }


            // End game condition
            if (Player1.getHP() <= 0 || Player2.getHP() <= 0 || Player1.getScore() >= 100 || Player2.getScore() >= 100) {
                Gameover = true;
                deleteLastGameFile();
                deleteLastGamePlayer();
                if (Player1.getHP() <= 0) {
                    System.out.println("PL1 died. PL2 Victory.");
                    break;
                } else if (Player1.getScore() >= 100) {
                    System.out.println("PL1 reached +100 scores. PL1 Victory");
                    break;
                }
                if (Player2.getHP() <= 0) {
                    System.out.println("PL2 died. PL1 Victory.");
                    break;
                } else if (Player2.getScore() >= 100) {
                    System.out.println("PL2 reached +100 scores. PL2 Victory");
                    break;
                }

            }

            // Check if the player wants to exit the game
            else if (Player.exitTheGame) {
                Gameover = true;
                System.out.println("Game ended by player's request.");
                saveGame(Gametiles);
            }

        }


    }

    @Override
    public void print(Player player, Player Player1, Player Player2) {

        System.out.println("╔═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╗");
        for (int i = 0; i < Gametiles.length; i++) {
            System.out.print("║");
            for (int j = 0; j < Gametiles[i].length; j++) {
                if (i - player.getY() >= -3 && i - player.getY() <= 3) {
                    if (j - player.getX() >= -3 && j - player.getX() <= 3) {

                        if (Gametiles[i][j] == null) {
                            System.out.print("     ║");
                        } else {
                            switch (Gametiles[i][j].toString()) {
                                case "PL1":
                                case "PL2":
                                    System.out.print(" " + WHITE_BACKGROUND + BLACK + Gametiles[i][j] + RESET + " ║");
                                    break;
                                case "TRS":
                                    System.out.print(" " + GREEN + Gametiles[i][j] + RESET + " ║");
                                    break;
                                case "UWL":
                                case "BWL":
                                    System.out.print(" " + YELLOW + Gametiles[i][j] + RESET + " ║");
                                    break;
                                case "MST":
                                case "BMB":
                                case "TNT":
                                    System.out.print(" " + RED + Gametiles[i][j] + RESET + " ║");
                                    break;
                                case "PRT":
                                    System.out.print(" " + BLUE + Gametiles[i][j] + RESET + " ║");
                                    break;
                                case "SPN":
                                    System.out.print(" " + PURPLE + Gametiles[i][j] + RESET + " ║");
                                    break;
                            }
                        }
                    } else {
                        System.out.print(" ??? ║");
                    }
                } else {
                    System.out.print(" ??? ║");
                }
            }
            System.out.println();
            if (i < Gametiles.length - 1) {
                System.out.println("╠═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╣");
            }
        }
        System.out.println("╚═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╝");

        System.out.println("PL1" + " Score: " + Player1.getScore() + " | " + "PL2" + " Score: " + Player2.getScore());
        System.out.println("PL1" + " HP: " + Player1.getHP() + " | " + "PL2" + " HP: " + Player2.getHP());
        System.out.println("PL1" + " Abilities -> " + Player1.getAbilities() + "\nPL2" + " Abilities -> " + Player2.getAbilities());
        System.out.println("------------- Turn: " + Turn + " " + player + "'s Turn , Choose an action -------------");
        System.out.println("W. Move Up - A. Move Left - S. Move Down - D. Move Right - D. Destruction - J. Long Jump - T. Spawn Trap - X. Exit the game - L. Logs for this game");
        System.out.println("in order to use your abilities first Enter the Direction key then the key representing the ability (e.g., DT)");

    }


    public static void saveGame(Object[][] gametiles) {
        try {
            File myfile = new File("Last game.txt");
            FileWriter myFileWriter = new FileWriter(myfile);
            if (!(myfile.exists())) {
                myfile.createNewFile();
            }
            for (int i = 0; i < gametiles.length; i++) {
                for (int j = 0; j < gametiles[i].length; j++) {
                    if (gametiles[i][j] instanceof Bomb || gametiles[i][j] instanceof Player || gametiles[i][j] instanceof Portal || gametiles[i][j] instanceof Spin || gametiles[i][j] instanceof Treasure || gametiles[i][j] instanceof Wall) {
                        myFileWriter.write(gametiles[i][j].toString());
                    } else {
                        Nulls newNull = new Nulls(j, i, "NUL");
                        gametiles[i][j] = newNull;
                        myFileWriter.write(gametiles[i][j].toString());
                    }
                    myFileWriter.write("\n");
                }
            }
            myFileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }


    public static void loadGame(Object[][] gametiles) {
        try {
            File myFile = new File("Last game.txt");
            if (myFile.exists()) {
                Scanner myFileReader = new Scanner(myFile);
                while (myFileReader.hasNextLine()) {
                    for (int i = 0; i < gametiles.length; i++) {
                        for (int j = 0; j < gametiles[i].length; j++) {
                            String token = myFileReader.nextLine();
                            if (token.equals("PL1")) {
                                // rad beshe as pl1

                            } else if (token.equals("PL2")) {
                                // rad beshe as pl2

                            } else if (token.equals("MST")) {
                                gametiles[i][j] = new Bomb(j, i, "MST", true, 5, 1);

                            } else if (token.equals("BMB")) {
                                gametiles[i][j] = new Bomb(j, i, "BMB", true, 10, 2);

                            } else if (token.equals("TNT")) {
                                gametiles[i][j] = new Bomb(j, i, "TNT", false, 15, 3);

                            } else if (token.equals("TRS")) {
                                gametiles[i][j] = new Treasure(j, i, "TRS", false);

                            } else if (token.equals("PRT")) {
                                gametiles[i][j] = new Portal(j, i, "PRT", false);

                            } else if (token.equals("SPN")) {
                                //bug
                                gametiles[i][j] = new Spin(j, i, "SPN", false, "");

                            } else if (token.equals("BWL")) {
                                gametiles[i][j] = new Wall(j, i, "BWL", true);

                            } else if (token.equals("UWL")) {
                                gametiles[i][j] = new Wall(j, i, "UWL", false);

                            } else if (token.equals("NUL")) {
                                gametiles[i][j] = null;

                            }
                        }
                    }
                }
            } else {
                System.out.println("this is the first time you're playing this game. load what game?????");
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        } catch (NoSuchElementException e) {

        }
    }

    public static void deleteLastGameFile() {
        File myfile = new File("Last game.txt");
        if (myfile.exists()) {
            myfile.delete();
        }
    }

    public static void saveLog(String lastTurnAction, int turn) {
        try {
            File myfile = new File("Logs.txt");
            FileWriter fileWriter = new FileWriter(myfile, true);
            if (!(myfile.exists())) {
                myfile.createNewFile();
            }
            fileWriter.write(turn + ") " + lastTurnAction + "\n");
            fileWriter.close();

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    public static void loadLog() {
        try {
            File myFile = new File("Logs.txt");
            if (myFile.exists()) {
                Scanner myFileReader = new Scanner(myFile);
                while (myFileReader.hasNextLine()) {
                    System.out.println(myFileReader.nextLine());
                }
                myFileReader.close();
            } else {
                System.out.println("there has been no action yet to see the log of them.");
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    public static void deleteLogsFile() {
        File logsFile = new File("Logs.txt");
        if (logsFile.exists()) {
            logsFile.delete();
        }
    }

    public static void savePlayers(Player player1, Player player2, int turn) {

        try {
            File myFile = new File("Last Players.txt");
            FileWriter fileWriter = new FileWriter(myFile);
            if (!(myFile.exists())) {
                myFile.createNewFile();
            }
            fileWriter.write(player1.Tag + "\n");
            fileWriter.write(player1.getX() + "\n");
            fileWriter.write(player1.getY() + "\n");
            fileWriter.write(player1.getHP() + "\n");
            fileWriter.write(player1.getScore() + "\n");
            fileWriter.write(player1.getDestructionCount() + "\n");
            fileWriter.write(player1.getLongJumpCount() + "\n");
            fileWriter.write(player1.getSpawnTrapCount() + "\n");
            fileWriter.write(player1.getLastTurnAction() + "\n");
            fileWriter.write(player2.Tag + "\n");
            fileWriter.write(player2.getX() + "\n");
            fileWriter.write(player2.getY() + "\n");
            fileWriter.write(player2.getHP() + "\n");
            fileWriter.write(player2.getScore() + "\n");
            fileWriter.write(player2.getDestructionCount() + "\n");
            fileWriter.write(player2.getLongJumpCount() + "\n");
            fileWriter.write(player2.getSpawnTrapCount() + "\n");
            fileWriter.write(player2.getLastTurnAction() + "\n");
            fileWriter.write(Integer.toString(turn));
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    public static int loadPlayers(Player player1, Player player2, int turn) {
        try {
            File myFile = new File("Last Players.txt");
            if (!myFile.exists()) {
                System.out.println("No saved game found.");
            } else {
                Scanner scanner = new Scanner(myFile);
                player1.setTag(scanner.nextLine());
                player1.setX(scanner.nextInt());
                player1.setY(scanner.nextInt());
                player1.setHP(scanner.nextInt());
                player1.setScore(scanner.nextInt());
                player1.setDestructionCount(scanner.nextInt());
                player1.setLongJumpCount(scanner.nextInt());
                player1.setSpawnTrapCount(scanner.nextInt());
                scanner.nextLine();
                player1.setLastTurnAction(scanner.nextLine());
                player2.setTag(scanner.nextLine());
                player2.setX(scanner.nextInt());
                player2.setY(scanner.nextInt());
                player2.setHP(scanner.nextInt());
                player2.setScore(scanner.nextInt());
                player2.setDestructionCount(scanner.nextInt());
                player2.setLongJumpCount(scanner.nextInt());
                player2.setSpawnTrapCount(scanner.nextInt());
                scanner.nextLine();
                player2.setLastTurnAction(scanner.nextLine());
                turn = Integer.parseInt(scanner.nextLine());
                scanner.close();
                Gametiles[player1.getY()][player1.getX()] = player1;
                Gametiles[player2.getY()][player2.getX()] = player2;
            }
            return turn;
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
        return turn;
    }

    public static void deleteLastGamePlayer() {
        File myfile = new File("Last Players.txt");
        if (myfile.exists()) {
            myfile.delete();
        }
    }

}