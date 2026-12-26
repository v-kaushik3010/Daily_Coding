// Last updated: 12/26/2026, 6:17:20 PM
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[100];
        for(int i: bulbs){
            arr[i-1] = arr[i-1]==0 ? 1: 0;
        }
        List<Integer> ll = new ArrayList<>();

        for(int i = 0; i < 100; i++){
            if(arr[i] ==1) ll.add(i+1);
        }

        return ll;
    }
}