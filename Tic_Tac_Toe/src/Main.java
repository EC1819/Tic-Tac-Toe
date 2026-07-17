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
        Random random = new Random();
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

            // Currently the AI/CPU is currently picking random numbers and if the spot is free, it can be placed
            int otherPosition = random.nextInt(9) + 1;
            // Making sure the spot is not taken from either the Player or AI
            while(playerPositions.contains(otherPosition) || aiPositions.contains(otherPosition)) {
                otherPosition = random.nextInt(9) + 1;
            }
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
                return "A.I wins";
            }
        }
        if (playerPositions.size() + aiPositions.size() == 9) {
            return "Draw";
        }
        return "";
    }
}