class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int ogColor = image[sr][sc];
        if (ogColor == color)
            return image;
        dfs(image, sr, sc, ogColor, color);
        return image;
    }

    public void dfs(int[][] image, int sr, int sc, int ogColor, int newColor) {
        int row = image.length;
        int col = image[0].length;
        if (sr < 0 || sc < 0 || sr >= row || sc >= col || image[sr][sc] != ogColor) {
            return;
        }

        image[sr][sc] = newColor;
        dfs(image, sr - 1, sc, ogColor, newColor);
        dfs(image, sr, sc + 1, ogColor, newColor);
        dfs(image, sr + 1, sc, ogColor, newColor);
        dfs(image, sr, sc - 1, ogColor, newColor);
    }
}