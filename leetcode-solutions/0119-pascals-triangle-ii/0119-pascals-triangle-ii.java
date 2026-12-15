class Solution {
    public List<Integer> getRow(int rowIndex) {
        ArrayList<Integer> res=new ArrayList<>();
        res.add(1);
        for(int i=1;i<=rowIndex;i++){
            ArrayList<Integer> row=new ArrayList<>();
            row.add(1);
            for(int j=1;j<i;j++){
                int val=res.get(j-1)+res.get(j);
                row.add(val);
                }
                row.add(1);
                res=row;
            }
            return res;
        }
        
    }

