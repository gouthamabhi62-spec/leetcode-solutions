class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] a=new int[nums1.length+nums2.length];
        System.arraycopy(nums1,0,a,0,nums1.length);
        System.arraycopy(nums2,0,a,nums1.length,nums2.length);
        Arrays.sort(a);
        double m=0;
        int mid=0;

        if((a.length%2)!=0){
            mid=a.length/2;
            m=a[mid];
        
        }else{
            mid=a.length/2;
            m=(a[mid-1]+a[mid])/2.0;

        }
        return m;
        
    }
}