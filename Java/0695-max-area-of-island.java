/*
 *
 * DFS
 *
 * Time complexity: O(m * n)
 * Space complexity: O(m * n)
 */
class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 1      // is land
                    && !visited[i][j]) { // is unvisited

                    int currentArea = wander(i, j, grid, visited);
                    maxArea = Math.max(maxArea, currentArea);
                }
            }
        }

        return maxArea;
    }

    private int wander(int i, int j, int[][] grid, boolean[][] visited) {
        if (i < 0 || i >= grid.length       // is row out of bounds
            || j < 0 || j >= grid[i].length // is column out of bounds
            || grid[i][j] == 0              // is water
            || visited[i][j]) {             // is already visited
            return 0;
        }

        visited[i][j] = true; // plant flag

        int area = 1;
        area += wander(i, j - 1, grid, visited); // left
        area += wander(i - 1, j, grid, visited); // top
        area += wander(i, j + 1, grid, visited); // right
        area += wander(i + 1, j, grid, visited); // bottom

        return area;
    }
}
