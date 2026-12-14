// Last updated: 12/14/2026, 5:12:27 PM
class Solution {
    public String[] createGrid(int m, int n) {
        String [] ans = new String [m];
        StringBuilder s = new StringBuilder();
        for(int i = 0; i <n; i++) s.append('.');
        ans[0] = s.toString();

        for(int i = 1; i < m  ; i++){
            StringBuilder sb = new StringBuilder();
            for(int j = 0; j < n; j++){
                if(j == n-1) sb.append('.');
                else sb.append('#');
            }
            ans[i] = sb.toString();
        }
        return ans;
    }
}