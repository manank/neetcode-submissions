class Solution {
  private static final int[][] directions = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

  public int orangesRotting(int[][] grid) {
    Deque<int[]> queue = new ArrayDeque<>();
    for (int r = 0; r < grid.length; r++) {
      for (int c = 0; c < grid[r].length; c++) {
        if (grid[r][c] == 2) {
          queue.offer(new int[] {r, c});
        }
      }
    }

    int minDays = bfs(grid, queue);

    // check if any fresh oranges are left
    for (int r = 0; r < grid.length; r++) {
      for (int c = 0; c < grid[r].length; c++) {
        if (grid[r][c] == 1) {
          return -1;
        }
      }
    }

    return minDays;
  }

  private int bfs(int[][] grid, Deque<int[]> queue) {
    int minutes = 0;

    if (queue.isEmpty()) {
      return minutes;
    }

    while (!queue.isEmpty()) {
      minutes++;
      int n = queue.size();
      for (int i = 0; i < n; i++) {
        int[] pos = queue.poll();

        for (int[] dir : directions) {
          int nr = pos[0] + dir[0];
          int nc = pos[1] + dir[1];

          if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[nr].length
              && grid[nr][nc] == 1) {
            grid[nr][nc] = 2;
            queue.offer(new int[] {nr, nc});
          }
        }
      }
    }

    return minutes - 1;
  }
}
