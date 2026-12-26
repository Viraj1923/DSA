class Solution {
    public int findKthPositive(int[] arr, int k) {
        int count = 0;
        Set<Integer> set = new HashSet<>();

        for (int i : arr) {
            set.add(i);
        }

        for (int i = 1; i <= arr[arr.length - 1]; i++) {
            if (!set.contains(i)) {
                count++;
            }

            if (count == k) {
                return i;
            }
        }

        return arr[arr.length - 1] + (k - count);
    }
}