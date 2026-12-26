// Last updated: 12/26/2026, 6:17:44 PM
class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c: s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0)+1);
        }
        if(map.size() <= k) return 0;

        List<Integer> ll = new ArrayList<>();
        for(int i : map.values()) ll.add(i);

        Collections.sort(ll);
        int ans = 0;
        for(int i = 0; i < ll.size() -k; i++ )
        ans += ll.get(i);
        

        return ans;

    }
}