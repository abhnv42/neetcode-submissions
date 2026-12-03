class Solution {
    public boolean isValidSudoku(char[][] board) {
        return areRowsValid(board) && areColumnsValid(board) && areGridsValid(board);
    }

    public boolean areRowsValid(char[][] board) {
        for(int i = 0; i < 9; i++) {
            char[] row = board[i];
            HashSet<Character> seen = new HashSet<>();
            for(char value : row) {
                if(value != '.' && !seen.add(value)) return false;
            }
        }
        return true;
    }

    public boolean areColumnsValid(char[][] board) {
        for(int column = 0; column < 9; column++) {
            HashSet<Character> seen = new HashSet<>();
            for(char[] row : board) {
                if(row[column] != '.' && !seen.add(row[column])) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean areGridsValid(char[][] board) {
        for(int gridRow = 0; gridRow < 9; gridRow += 3) {
            for (int gridColumn = 0; gridColumn < 9; gridColumn += 3) {
                Set<Character> seen = new HashSet<>();
                for (int row = gridRow; row < gridRow + 3; row++) {
                    for (int column = gridColumn; column < gridColumn + 3; column++) {
                        char value = board[row][column];

                        if(value != '.' && !seen.add(value)) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}
