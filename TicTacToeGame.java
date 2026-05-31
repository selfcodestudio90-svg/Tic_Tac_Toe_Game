import java.util.*;

public class TicTacToeGame {
    public static void main (String []args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Welcome to our SelfCode Studio");
        
        // 1. Player Names
        System.out.println("Enter First Player Name");
        String Player1 = sc.nextLine();
        System.out.println("Enter Second Player Name");
        String Player2 = sc.nextLine();
        
        // 2. Sign Selection
        System.out.println("First Player please select your sign from (O) or (X)");
        char Sign1 = sc.next().charAt(0);
        System.out.println("Second Player please Select Your sign ");
        char Sign2 = sc.next().charAt(0);
        
        // Convert to uppercase to make checks easier
        if (Sign1 == 'x') Sign1 = 'X';
        if (Sign1 == 'o') Sign1 = 'O';
        if (Sign2 == 'x') Sign2 = 'X';
        if (Sign2 == 'o') Sign2 = 'O';
        
        // Validate Signs
        if ((Sign1 != Sign2) && (Sign1 == 'X' || Sign1 == 'O') && (Sign2 == 'X' || Sign2 == 'O')) {
            
            // 3. Numbered Grid Layout (0 to 8)
            char[][] matrix = {
                {'0', '1', '2'},
                {'3', '4', '5'},
                {'6', '7', '8'}
            };
            
            char activePlayerSign = Sign1;
            String activePlayerName = Player1;
            int totalMoves = 0;
            boolean gameWon = false;
            
            // 4. Main Game Loop (Up to 9 turns)
            while (totalMoves < 9 && !gameWon) {
                
                // Print the current board state
                System.out.println("\nCurrent Board:");
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        System.out.print(matrix[i][j] + " ");     
                    }
                    System.out.println();
                } 
                
                // Get player choice
                System.out.println("\nNow! " + activePlayerName + "'s turn.");
                System.out.print("Enter location number (0-8) where you want to place " + activePlayerSign + ": ");
                int location = sc.nextInt();
                
                // Convert 0-8 choice into exact row and column indices
                int row = location / 3;
                int col = location % 3;
                
                // Validate if choice is valid and not already taken
                if (location < 0 || location > 8 || matrix[row][col] == Sign1 || matrix[row][col] == Sign2) {
                    System.out.println("Invalid move or spot already taken! Try again.");
                    continue; // Skip rest of loop, restart current turn
                }
                
                // Update matrix with player's sign
                matrix[row][col] = activePlayerSign;
                totalMoves++;
                
                // 5. Check All Winning Conditions
                // Rows
                if (matrix[0][0] == activePlayerSign && matrix[0][1] == activePlayerSign && matrix[0][2] == activePlayerSign) gameWon = true;
                if (matrix[1][0] == activePlayerSign && matrix[1][1] == activePlayerSign && matrix[1][2] == activePlayerSign) gameWon = true;
                if (matrix[2][0] == activePlayerSign && matrix[2][1] == activePlayerSign && matrix[2][2] == activePlayerSign) gameWon = true;
                
                // Columns
                if (matrix[0][0] == activePlayerSign && matrix[1][0] == activePlayerSign && matrix[2][0] == activePlayerSign) gameWon = true;
                if (matrix[0][1] == activePlayerSign && matrix[1][1] == activePlayerSign && matrix[2][1] == activePlayerSign) gameWon = true;
                if (matrix[0][2] == activePlayerSign && matrix[1][2] == activePlayerSign && matrix[2][2] == activePlayerSign) gameWon = true;
                
                // Diagonals
                if (matrix[0][0] == activePlayerSign && matrix[1][1] == activePlayerSign && matrix[2][2] == activePlayerSign) gameWon = true;
                if (matrix[0][2] == activePlayerSign && matrix[1][1] == activePlayerSign && matrix[2][0] == activePlayerSign) gameWon = true;
                
                if (gameWon) {
                    System.out.println("\nCongratulations! " + activePlayerName + " wins!");
                } else {
                    // Switch turns cleanly using standard variables
                    if (activePlayerSign == Sign1) {
                        activePlayerSign = Sign2;
                        activePlayerName = Player2;
                    } else {
                        activePlayerSign = Sign1;
                        activePlayerName = Player1;
                    }
                }
            }
            
            // Print final layout one last time
            System.out.println("\nFinal Board:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(matrix[i][j] + " ");     
                }
                System.out.println();
            }
            
            if (!gameWon) {
                System.out.println("\nMatch drawn!");
            }
            
        } else {
            System.out.println("Invalid! Signs must be X or O, and both players cannot pick the same sign.");
        }
        
        sc.close();
    }
}
