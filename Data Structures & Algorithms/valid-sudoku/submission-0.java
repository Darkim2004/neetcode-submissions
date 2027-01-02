public class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> rows = new HashMap<Integer, Set<Character>>();
        Map<Integer, Set<Character>> columns = new HashMap<Integer, Set<Character>>();
        Map<Integer, Set<Character>> squares = new HashMap<Integer, Set<Character>>();

        for (int row = 0; row < board.length; row++) {
            rows.put(row, new HashSet<>());
            for (int column = 0; column < board.length; column++) {
                char c = board[row][column];
                if (c == '.') {
                    continue;
                }

                // Row check
                Set<Character> rowSet = rows.get(row);
                if (rowSet.contains(c)) {
                    return false;
                } else {
                    rowSet.add(c);
                }

                // Column check
                if (!columns.containsKey(column) || columns.get(column) == null) {
                    columns.put(column, new HashSet<>());
                }

                Set<Character> columnSet = columns.get(column);
                if (columnSet.contains(c)) {
                    return false;
                } else {
                    columnSet.add(c);
                }

                // Square check
                int square = row/3 * 3 + column/3;
                if (!squares.containsKey(square) || squares.get(square) == null) {
                    squares.put(square, new HashSet<>());
                }
                Set<Character> squareSet = squares.get(square);
                if (squareSet.contains(c)) {
                    return false;
                } else {
                    squareSet.add(c);
                }
            }
        }
        return true;
    }
}