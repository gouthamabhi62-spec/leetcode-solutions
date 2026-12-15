class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> res=new ArrayList<>();
        if(s.length()<p.length()){
            return res;
        }
        int [] pfreq=new int[26];
        int [] wfreq=new int [26];
        for(int i=0;i<p.length();i++){
            pfreq[p.charAt(i)-'a']++;
        }
        for(int i=0;i<p.length();i++){
            wfreq[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(pfreq,wfreq)){
            res.add(0);
        }
        for(int i=p.length();i<s.length();i++){
            wfreq[s.charAt(i-p.length())-'a']--;
            wfreq[s.charAt(i)-'a']++;
            if(Arrays.equals(pfreq,wfreq)){
                res.add(i-p.length()+1);
            }
        }
        return res;
    }
}