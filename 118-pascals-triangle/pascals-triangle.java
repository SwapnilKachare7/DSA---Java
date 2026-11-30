class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> list = new ArrayList<>();

        for(int row = 0; row < numRows; row++){
            ArrayList<Integer> rows = new ArrayList<>();
            for(int col = 0; col <= row; col++){
                if(col == 0 || col == row){
                    rows.add(1);
                }
                else{
                    rows.add(list.get(row - 1).get(col - 1) + list.get(row - 1).get(col));
                }
            }
            list.add(rows);
        }
        return list;
    }
}