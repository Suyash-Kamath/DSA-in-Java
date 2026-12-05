
import java.util.*;

public class StepsByKnight {

    /*
     * PROBLEM:
     * Find the minimum number of moves required by a Knight
     * to reach the target position on an 8 x 8 chessboard.
     *
     * APPROACH:
     * BFS (Breadth First Search) using Queue.
     *
     * WHY BFS?
     * Every Knight movement has an equal cost of 1.
     * BFS explores all possible positions level by level.
     * Therefore, the first time we reach the target,
     * we get the minimum number of moves.
     *
     *
     * IMPORTANT OBSERVATIONS:
     *
     * 1. Input coordinates are 1-based indexing.
     *    Convert them into 0-based indexing.
     *
     * 2. A Knight has exactly 8 possible movements.
     *    Track them using dx[] and dy[].
     *
     * 3. Use visited[][] to avoid revisiting positions.
     *    This prevents infinite loops and duplicate processing.
     *
     * 4. Use isSafe() to validate newly generated coordinates.
     *
     *
     * BFS PATTERN:
     *
     * 1. Insert initial state into Queue.
     *    Mark initial position as visited.
     *
     * 2. Remove the front element from Queue.
     *
     * 3. Generate all 8 possible next positions
     *    using dx[] and dy[].
     *
     * 4. Check whether the new coordinate is valid.
     *    If invalid or already visited, skip it.
     *
     * 5. If target is reached, return steps + 1.
     *
     * 6. Otherwise, mark visited and insert into Queue.
     *
     * 7. Repeat until Queue becomes empty.
     */

    static final int N = 8;

    // All 8 possible Knight movements.
    //
    // dx[] -> Change in row.
    // dy[] -> Change in column.
    //
    // Example:
    // dx[0] = -2, dy[0] = 1
    // Move 2 rows up and 1 column right.

    static int[] dx = {-2, -1, 1, 2, 2, 1, -1, -2};
    static int[] dy = {1, 2, 2, 1, -1, -2, -2, -1};


    // isSafe():
    // Checks whether the newly generated coordinate is valid.
    //
    // Conditions:
    // 1. Row must be within the chessboard.
    // 2. Column must be within the chessboard.
    // 3. Position must not have been visited before.

    private static boolean isSafe(
            int row,
            int col,
            boolean[][] visited
    ) {

        return row >= 0 &&
               row < N &&
               col >= 0 &&
               col < N &&
               !visited[row][col];
    }


    public static int minStepToReachTarget(
            int knightPos[],
            int targetPos[]
    ) {

        // STEP 1: Convert 1-based indexing into 0-based indexing.
        //
        // Input coordinates:
        // Starting position = (1, 1)
        // Target position   = (8, 8)
        //
        // Converted coordinates:
        // Starting position = (0, 0)
        // Target position   = (7, 7)

        int startRow = knightPos[0] - 1;
        int startCol = knightPos[1] - 1;

        int targetRow = targetPos[0] - 1;
        int targetCol = targetPos[1] - 1;


        // STEP 2: Edge case.
        // If Knight is already at the target,
        // no movement is required.

        if (startRow == targetRow && startCol == targetCol) {
            return 0;
        }


        // STEP 3: Create visited array.
        //
        // visited[row][col] = true means that
        // the particular position has already been visited.
        //
        // Initially, all positions are false.

        boolean[][] visited = new boolean[N][N];


        // STEP 4: Create Queue using ArrayDeque.
        //
        // Each element stores:
        // {row, col, steps}
        //
        // row   -> Current row of Knight.
        // col   -> Current column of Knight.
        // steps -> Number of moves taken to reach this position.
        //
        // offer() -> Insert element at rear.
        // poll()  -> Remove element from front.
        //
        // ArrayDeque follows FIFO when used as a Queue.

        Queue<int[]> queue = new ArrayDeque<>();


        // STEP 5: Insert initial state into Queue.
        //
        // Initially, Knight is at the starting position.
        // Number of moves taken = 0.

        queue.offer(new int[]{startRow, startCol, 0});


        // Mark initial position as visited immediately.
        //
        // This prevents the starting position from
        // being inserted again during BFS traversal.

        visited[startRow][startCol] = true;


        // STEP 6: Start BFS traversal.

        while (!queue.isEmpty()) {


            // STEP 7: Remove the front element from Queue.
            //
            // FIFO -> First In First Out.
            //
            // BFS processes the earliest inserted position first.

            int[] current = queue.poll();

            int row = current[0];
            int col = current[1];
            int steps = current[2];


            // STEP 8: Generate all 8 possible Knight movements.
            //
            // For every current position, calculate
            // its possible next positions using dx[] and dy[].

            for (int i = 0; i < 8; i++) {

                // Generate new coordinates.

                int newRow = row + dx[i];
                int newCol = col + dy[i];


                // STEP 9: Validate the new coordinate.
                //
                // If the coordinate is outside the board
                // OR already visited, skip this movement
                // and continue with the next Knight movement.

                if (!isSafe(newRow, newCol, visited)) {
                    continue;
                }


                // STEP 10: Check whether the target is reached.
                //
                // If yes, return steps + 1.
                //
                // Why +1?
                // Because one additional Knight movement
                // is required to reach this newly generated position.

                if (newRow == targetRow && newCol == targetCol) {
                    return steps + 1;
                }


                // STEP 11: Mark the new position as visited.
                //
                // Mark it before inserting into Queue.
                // This prevents duplicate insertions.

                visited[newRow][newCol] = true;


                // STEP 12: Insert the new state into Queue.
                //
                // Distance to the new position = current steps + 1.

                queue.offer(new int[]{
                    newRow,
                    newCol,
                    steps + 1
                });

            }
        }


        // If Queue becomes empty, no valid path was found.
        // On a standard 8 x 8 chessboard, every square
        // is reachable from every other square.

        return -1;
    }


    public static void main(String[] args) {

        int knightPos[] = {1, 1};
        int targetPos[] = {8, 8};

        int result = minStepToReachTarget(knightPos, targetPos);

        System.out.println("Minimum steps required: " + result);
    }
}
