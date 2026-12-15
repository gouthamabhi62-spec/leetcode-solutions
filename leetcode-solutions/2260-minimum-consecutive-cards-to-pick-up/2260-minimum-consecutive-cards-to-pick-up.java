class Solution {
    public int minimumCardPickup(int[] cards) {
        HashSet<Integer> set= new HashSet<>();
        int l=0;
        int min=Integer.MAX_VALUE;
        for(int r=0;r<cards.length;r++){
            while(set.contains(cards[r])){
                min=Math.min(min,r-l+1);
                set.remove(cards[l]);
                l++;
            }
            set.add(cards[r]);
        }
        return min==Integer.MAX_VALUE? -1:min;
    }
}