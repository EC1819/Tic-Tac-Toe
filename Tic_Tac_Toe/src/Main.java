import java.util.*;

public class Main {

    // Tracks the spots on the board that are taken by the Player/Human
    static ArrayList<Integer> playerPositions =new ArrayList<>();
    // Tracks the spots in which the AI/CPu has taken on the board
    static ArrayList<Integer> aiPositions =new ArrayList<>();
    // Writing out all the possible ways to win and storing them
    static final List<List<Integer>> winConditions = List.of(
            List.of(1, 2, 3), //topRow
            List.of(4, 5, 6), //middleRow
            List.of(7, 8, 9), //bottomRow
            List.of(1, 4, 7), //leftColumn
            List.of(2, 5, 8), //middleColumn
            List.of(3, 6, 9), //rightColumn
            List.of(1, 5, 9), //leftDiagonal
            List.of(3, 5, 7) //rightDiagonal
    );

    public static void main(String[] args) {

        // Setting up the tic-tac-toe board using a 5x5 char array
        char[][] gameBoard = {
                {' ', '|', ' ', '|', ' '},
                {'-', '+', ' ', '+', '-'},
                {' ', '|', ' ', '|', ' '},
                {'-', '+', ' ', '+', '-'},
                {' ', '|', ' ', '|', ' '}};

        createBoard(gameBoard);

        Scanner scan = new Scanner(System.in);
        while (true) {

            System.out.println("Please choose a placement spot (1-9)");
            int playerPosition = scan.nextInt();
            // Making sure that nothing is placed on a spot that is already taken from either the Player or AI
            while(playerPositions.contains(playerPosition) || aiPositions.contains(playerPosition)) {
                System.out.println("Spot is already taken. Please choose another position");
                playerPosition = scan.nextInt();
            }
            placement(gameBoard, playerPosition, "Player");
            createBoard(gameBoard);
            System.out.println(" ");
            String result = winCondition();
            if(!result.isEmpty()) {
                System.out.println(result);
                break;
            }

            // The AI/CPU is currently using minimax to play optimally and be a challenge
            int otherPosition = bestMove();
            placement(gameBoard, otherPosition, "other");
            createBoard(gameBoard);

            result = winCondition();
            if(!result.isEmpty()) {
                System.out.println(result);
                break;
            }
        }
    }

    // Helper method to print out the game board
    public static void createBoard(char[][] gameBoard) {
        for (char[] row : gameBoard) {
            for (char character : row) {
                System.out.print(character);
            }
            System.out.println();
        }
    }

    // Helper method to refresh the game board after each move
    public static void placement(char[][] gameBoard, int position, String user) {

        char symbol;

        if(user.equals("Player")) {
            symbol = 'X';
            playerPositions.add(position);
        } else {
            symbol = 'O';
            aiPositions.add(position);
        }
        switch (position) {
            case 1:
                gameBoard[0][0] = symbol;
                break;
            case 2:
                gameBoard[0][2] = symbol;
                break;
            case 3:
                gameBoard[0][4] = symbol;
                break;
            case 4:
                gameBoard[2][0] = symbol;
                break;
            case 5:
                gameBoard[2][2] = symbol;
                break;
            case 6:
                gameBoard[2][4] = symbol;
                break;
            case 7:
                gameBoard[4][0] = symbol;
                break;
            case 8:
                gameBoard[4][2] = symbol;
                break;
            case 9:
                gameBoard[4][4] = symbol;
                break;
            default:
                break;
        }
    }

    // Helper method to dictate the win conditions and check if a winner has appeared
    public static String winCondition() {

        // Going through each list of numbers and checking if either the Player or AI has all of them to win the game
        for(List<Integer> integers : winConditions) {
            if(playerPositions.containsAll(integers)) {
                return "Congrats you won";
            } else if (aiPositions.containsAll(integers)) {
                return "The A.I wins";
            }
        }
        if (playerPositions.size() + aiPositions.size() == 9) {
            return "Draw";
        }
        return "";
    }

    // Go through all the spots and check if they are free and add them to a list
    public static List<Integer> openSpots() {
        List<Integer> spots = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            if (!playerPositions.contains(i) && !aiPositions.contains(i)) {
                spots.add(i);
            }
        }
        return spots;
    }

    // Dictating if the Player or AI won or if a draw occurred
    public static String currentGameState() {
        for(List<Integer> integers : winConditions) {
            if(playerPositions.containsAll(integers)) {
                return "Player";
            } else if (aiPositions.containsAll(integers)) {
                return "AI";
            }
        }
        if (playerPositions.size() + aiPositions.size() == 9) {
            return "Draw";
        }
        return "";
    }

    public static int minimax (boolean aiTurn, int depth) {
        // Checking if the game has ended and if so determining a score depending on who won and at what depth
        String result = currentGameState();
        switch (result) {
            case "Player" -> {
                return -10 + depth;
            }
            case "AI" -> {
                return 10 - depth;
            }
            case "Draw" -> {
                return 0;
            }
        }

        int bestScore;

        if (aiTurn) {
            //On the AI's turn, it's trying to maximize it's score, and we want the placeholder to lose to a real score
            bestScore = Integer.MIN_VALUE;
        } else {
            //It's the humans turn, and it's trying to minimize the AI's score, so any smaller score is better
            bestScore = Integer.MAX_VALUE;
        }
        for (int spot: openSpots()) {
            if (aiTurn) {
                aiPositions.add(spot);
            } else {
                playerPositions.add(spot);
            }
            int score = minimax(!aiTurn, depth + 1);

            if (aiTurn) {
                aiPositions.remove(Integer.valueOf(spot));
            } else {
                playerPositions.remove(Integer.valueOf(spot));
            }

            bestScore = aiTurn ? Math.max(bestScore, score) : Math.min(bestScore, score);
        }
        return bestScore;
    }

    public static int bestMove() {
        int bestScore = Integer.MIN_VALUE;
        int bestMove = -1;
        for (int spot: openSpots()) {
            aiPositions.add(spot);
            int score = minimax(false, 0);
            aiPositions.remove(Integer.valueOf(spot));

            if (score > bestScore) {
                bestScore = score;
                bestMove = spot;
            }
        }
        return bestMove;
    }
}