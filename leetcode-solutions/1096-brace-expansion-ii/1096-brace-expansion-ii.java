class Solution {
    TreeSet<String> ans=new TreeSet<>();
    void search(String s){
        int c=s.indexOf('}');
        if(c==-1){
            ans.add(s);
            return;
        }
        int o=s.lastIndexOf('{',c);
        String l=s.substring(0,o);
        String r=s.substring(c+1);
        String m=s.substring(o+1,c);
        for( String ch:m.split(",")){
            search(l+ch+r);
        }
    }
    public List<String> braceExpansionII(String expression) {
        search(expression);
        return new ArrayList<>(ans);
    }
}