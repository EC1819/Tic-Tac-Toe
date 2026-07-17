import java.util.*;

public class Main {

    static ArrayList<Integer> playerPositions =new ArrayList<Integer>();
    static ArrayList<Integer> otherPlayerPositions =new ArrayList<Integer>();

    public static void main(String[] args) {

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
            while(playerPositions.contains(playerPosition) || otherPlayerPositions.contains(playerPosition)) {
                System.out.println("Spot is already taken. Please choose another position");
                playerPosition = scan.nextInt();
            }
            placement(gameBoard, playerPosition, "Player");
            String result = winCondition();
            if(!result.isEmpty()) {
                System.out.println(result);
                break;
            }

            Random random = new Random();
            int otherPosition = random.nextInt(9) + 1;
            while(playerPositions.contains(otherPosition) || otherPlayerPositions.contains(otherPosition)) {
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

    public static void createBoard(char[][] gameBoard) {
        for (char[] row : gameBoard) {
            for (char character : row) {
                System.out.print(character);
            }
            System.out.println();
        }
    }

    public static void placement(char[][] gameBoard, int position, String user) {

        char symbol = ' ';

        if(user.equals("Player")) {
            symbol = 'X';
            playerPositions.add(position);
        } else {
            symbol = 'O';
            otherPlayerPositions.add(position);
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

    public static String winCondition() {

        List<Integer> topRow = Arrays.asList(1, 2, 3);
        List<Integer> middleRow = Arrays.asList(4, 5, 6);
        List<Integer> bottomRow = Arrays.asList(7, 8, 9);

        List<Integer> leftColumn = Arrays.asList(1, 4, 7);
        List<Integer> middleColumn = Arrays.asList(2, 5, 8);
        List<Integer> rightColumn = Arrays.asList(3, 6, 9);

        List<Integer> leftDiagonal = Arrays.asList(1, 5, 9);
        List<Integer> rightDiagonal = Arrays.asList(3, 5, 7);

        List<List>  winConditions = new ArrayList<>();
        winConditions.add(topRow);
        winConditions.add(middleRow);
        winConditions.add(bottomRow);

        winConditions.add(leftColumn);
        winConditions.add(middleColumn);
        winConditions.add(rightColumn);

        winConditions.add(leftDiagonal);
        winConditions.add(rightDiagonal);

        for(List l : winConditions) {
            if(playerPositions.containsAll(l)) {
                return "Congrats you won";
            } else if (otherPlayerPositions.containsAll(l)) {
                return "A.I wins";
            }
        }
        if (playerPositions.size() + otherPlayerPositions.size() == 9) {
            return "Draw";
        }
        return "";
    }
}