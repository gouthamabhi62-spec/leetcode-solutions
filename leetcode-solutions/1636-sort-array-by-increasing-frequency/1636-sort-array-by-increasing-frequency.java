class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer,Integer> tb=new HashMap<>();
        for(int num:nums){
            tb.put(num,tb.getOrDefault(num,0)+1);
        }
        Integer [] arr= new Integer[nums.length];
        for(int i=0;i<nums.length;i++){
            arr[i]=nums[i];
        }
        Arrays.sort(arr,(a,b)->{
            if(tb.get(a).equals(tb.get(b))){
                return b-a;
            }else{

            return tb.get(a)-tb.get(b);}
        });
        for(int i=0;i<nums.length;i++){
            nums[i]=arr[i];
        }
        return nums;

    }
}