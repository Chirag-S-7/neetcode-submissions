class Solution {
    fun numIslands(grid: Array<CharArray>): Int {
        var islands = 0
        val m = grid.size
        val n = grid[0].size
        val dir = arrayOf(
            intArrayOf(0,1),
            intArrayOf(1,0),
            intArrayOf(0,-1),
            intArrayOf(-1,0)
        )
        fun dfs(i:Int,j:Int){
            if(i !in (0 until m) || j!in (0 until n) 
                || grid[i][j]=='0') 
                return 
            grid[i][j]='0'
            for(k in 0 until 4){
                dfs(i+dir[k][0],j+dir[k][1])
            }
        }
        for(i in 0 until m){
            for(j in 0 until n){
                if(grid[i][j]=='1'){
                    islands++
                    dfs(i,j)
                }
            }
        }
        return islands
    }
}
