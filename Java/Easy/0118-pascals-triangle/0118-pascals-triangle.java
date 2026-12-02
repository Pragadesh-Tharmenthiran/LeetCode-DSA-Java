class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> list = new ArrayList<>();

        for (int row = 0; row < numRows; row++) {
            List<Integer> current = new ArrayList<>();

            for (int assignOne = 0; assignOne <= row; assignOne++) {
                current.add(1);
            }

            for (int col = 1; col < row; col++) {
                int value = list.get(row-1).get(col-1) + list.get(row-1).get(col);
                current.set(col,value);
            }

            list.add(current);
        }
        return list;
    }
}