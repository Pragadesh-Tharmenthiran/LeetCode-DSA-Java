class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> triangle = new ArrayList<>();

        for (int i = 0; i <= rowIndex; i++) {

            List<Integer> current = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                current.add(1);
            }

            for (int col = 1; col < i; col++) {
                int value = triangle.get(i - 1).get(col - 1) + triangle.get(i - 1).get(col);
                current.set(col,value);
            }

            triangle.add(current);

        }
        return triangle.get(triangle.size() - 1);
    }
}