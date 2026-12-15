import java.util.ArrayList;

/**
 * One n-by-n slider-puzzle board. A Board is IMMUTABLE: once it is built,
 * its tiles never change. neighbors() and twin() build NEW boards.
 *
 * Tiles are the numbers 1 .. n*n-1, and 0 stands for the blank square.
 * Goal board (3-by-3):   1 2 3
 *                        4 5 6
 *                        7 8 0
 *
 * Fill in every method marked TODO, in the order of the handout's steps.
 * Run BoardTests after each step.
 */
public class Board {

    // Suggested fields. You may add more (for example, where the blank is).
    private int[][] tiles;   // your own private copy of the tiles
    private int n;           // the board is n-by-n
    private int hamming;     // Step B2: calculate once in the constructor, then return it
    private int manhattan;   // Step B2: calculate once in the constructor, then return it

    /**
     * Build a board from an n-by-n array, where tiles[row][col] is the tile at (row, col).
     */
    public Board(int[][] tiles) {
        // TODO (Step B1): save n, and COPY the tiles into your own new array.
        //                 Do not just write this.tiles = tiles: the caller could change it later.
        this.n = tiles.length;
        this.tiles = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                this.tiles[i][j] = tiles[i][j];
                int rightSpot = n * i + j;
                int tile = tiles[i][j] - 1;
                if(tile != -1 && tile != rightSpot){
                    hamming++;
                    manhattan += Math.abs(tile / n - (rightSpot / n)) + Math.abs(tile % n - (rightSpot % n));
                }
            }
        }
        // TODO (Step B2): while you copy, add up hamming and manhattan.
        //                 Skip the blank (0): it is not a tile.
    }

    /** n, then the n rows of tiles (0 for the blank). Example for a 3-by-3 board:
     *   3
     *    8  1  3
     *    4  0  2
     *    7  6  5
     */
    @Override
    public String toString() {
        String str = "" + n;
        // TODO (Step B1): build the string with a StringBuilder.
        //                 Tip: String.format("%2d ", tile) lines the numbers up.
        for(int[] r : tiles){
            str += "\n";
            for(int t : r){
                str += " " + t;
            }
        }
        return str;
    }

    /** The board size n. */
    public int dimension() {
        return n;   // TODO (Step B1)
    }

    /** Number of tiles out of place (the blank does not count). */
    public int hamming() {
        return hamming;  // TODO (Step B2): return the value you calculated in the constructor
    }

    /** Sum, over all tiles, of the rows + columns each tile is away from its goal spot. */
    public int manhattan() {
        return manhattan;  // TODO (Step B2): return the value you calculated in the constructor
    }

    /** Is this the goal board? */
    public boolean isGoal() {
        return hamming == 0;   // TODO (Step B3). Hint: which distance is 0 exactly at the goal?
    }

    /** Same size and the same tile in every position? */
    @Override
    public boolean equals(Object y) {
        // TODO (Step B3):
        //   1. if y is this same object, return true
        //   2. if y is null, or y.getClass() != this.getClass(), return false
        //   3. cast y to a Board; different n means not equal
        //   4. compare every tile
        if(this == y){
            return true;
        }
        if(y == null || y.getClass() != this.getClass()){
            return false;
        }
        if(((Board) y).n != this.n){
            return false;
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(this.tiles[i][j] != ((Board) y).tiles[i][j]){
                    return false;
                }
            }
        }
        return true;
    }

    /** Every board one move away: 2, 3 or 4 boards depending on where the blank is. */
    public Iterable<Board> neighbors() {
        // TODO (Step B4):
        //   1. find the blank (or remember its position in the constructor)
        //   2. for each direction (up, down, left, right) that stays on the board:
        //        copy the tiles, swap the blank with that tile, and add new Board(copy) to a list
        //   3. return the list (a java.util.ArrayList<Board> is an Iterable<Board>)
        int[] xy = findBlank();
        ArrayList<Board> boards = new ArrayList<>();
        if(isValid(xy[0] + 1, xy[1])){
            int[][] newBoard = makeCopy(tiles);
            newBoard[xy[0]][xy[1]] = newBoard[xy[0] + 1][xy[1]];
            newBoard[xy[0] + 1][xy[1]] = 0;
            boards.add(new Board(newBoard));
        }
        if(isValid(xy[0] - 1, xy[1])){
            int[][] newBoard = makeCopy(tiles);
            newBoard[xy[0]][xy[1]] = newBoard[xy[0] - 1][xy[1]];
            newBoard[xy[0] - 1][xy[1]] = 0;
            boards.add(new Board(newBoard));
        }
        if(isValid(xy[0], xy[1] + 1)){
            int[][] newBoard = makeCopy(tiles);
            newBoard[xy[0]][xy[1]] = newBoard[xy[0]][xy[1] + 1];
            newBoard[xy[0]][xy[1] + 1] = 0;
            boards.add(new Board(newBoard));
        }
        if(isValid(xy[0], xy[1] - 1)){
            int[][] newBoard = makeCopy(tiles);
            newBoard[xy[0]][xy[1]] = newBoard[xy[0]][xy[1] - 1];
            newBoard[xy[0]][xy[1] - 1] = 0;
            boards.add(new Board(newBoard));
        }
        return boards;
    }

    private int[] findBlank(){
        int[] blank = new int[2];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(tiles[i][j] == 0){
                    blank[0] = i;
                    blank[1] = j;
                    return blank;
                }
            }
        }
        return blank;
    }

    private boolean isValid(int x, int y){
        return x > -1 && x < n && y > -1 && y < n;
    }

    private int[][] makeCopy(int[][] board){
        int[][] newTiles = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                newTiles[i][j] = board[i][j];
            }
        }
        return newTiles;
    }

    /** A board made by swapping one pair of tiles (never the blank). */
    public Board twin() {
        // TODO (Step B5): copy the tiles and swap the first two tiles of row 0.
        //                 If the blank is in row 0, use row 1 instead.
        int[][] newTiles = makeCopy(tiles);
        int[] xy = findBlank();
        if(xy[0] == 0){
            int temp = newTiles[1][0];
            newTiles[1][0] = newTiles[1][1];
            newTiles[1][1] = temp;
        }
        else{
            int temp = newTiles[0][0];
            newTiles[0][0] = newTiles[0][1];
            newTiles[0][1] = temp;
        }
        return new Board(newTiles);
    }

    /** Quick check: prints the example board from the assignment page. */
    public static void main(String[] args) {
        int[][] t = { {8, 1, 3}, {4, 0, 2}, {7, 6, 5} };
        Board b = new Board(t);
        System.out.println(b);
        System.out.println("dimension = " + b.dimension());   // 3
        System.out.println("hamming   = " + b.hamming());     // 5
        System.out.println("manhattan = " + b.manhattan());   // 10
        System.out.println("isGoal    = " + b.isGoal());      // false
    }
}
