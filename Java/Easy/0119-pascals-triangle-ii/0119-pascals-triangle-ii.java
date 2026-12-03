class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> current = new ArrayList<>();
        current.add(1);
        long prev = 1;
        for (int k = 1; k <= rowIndex; k++) {
            long next = prev * (rowIndex - k + 1) / k;
            current.add((int) next);
            prev = next;
        }
        return current;
    }
}