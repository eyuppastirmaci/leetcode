/*
 *
 * DFS
 *
 * Time complexity: O(m * n)
 * Space complexity: O(m * n)
 */
class Solution {
    public int numIslands(char[][] grid) {
        int islandCount = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '1'    // is land
                    && !visited[i][j]) { // is unvisited
                    islandCount++;
                    wander(i, j, grid, visited);
                }
            }
        }

        return islandCount;
    }

    private void wander(int i, int j, char[][] grid, boolean[][] visited) {
        if (i < 0 || i >= grid.length       // is row out of bounds
            || j < 0 || j >= grid[i].length // is column out of bounds
            || grid[i][j] == '0'            // is water
            || visited[i][j]) {             // is already visited
            return;
        }

        visited[i][j] = true; // plant flag

        wander(i, j-1, grid, visited); // visit left
        wander(i-1, j, grid, visited); // visit top
        wander(i, j+1, grid, visited); // visit right
        wander(i+1, j, grid, visited); // visit bottom
    }
}