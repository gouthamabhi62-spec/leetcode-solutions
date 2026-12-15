class Solution {
    public int gcd(int a,int n){
        while(n!=0){
            int temp=n;
            n=a%n;
            a=temp;
        }
        return a;
    }
    public int lcm(int a, int n) {
        return (a * n) / gcd(a, n);
    }
    public int smallestEvenMultiple(int n) {
        return lcm(2,n);
    }
}