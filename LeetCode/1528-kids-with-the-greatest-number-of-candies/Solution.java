import java.util.*;

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> arr = new ArrayList<>();
        int maxcandies = candies[0];
        for(int i = 0; i < candies.length; i++) {
            maxcandies = Math.max(maxcandies, candies[i]);
        }
        for(int i = 0; i < candies.length; i++) {
            if(candies[i] + extraCandies >= maxcandies) {
                arr.add(true);
            }
            else {
                arr.add(false);
            }
        }
        return arr;
    }
}