class Solution {
    public long countVowels(String word) {
        long n = word.length();
        long sum = 0;

        for (int i = 0; i < n; i++) {
            char ch = word.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                sum += (long) (i + 1) * (n - i);
            }
        }

        return sum;
    }
}