class Solution {
    public int findKthPositive(int[] arr, int k) {

        ArrayList<Integer> missing = new ArrayList<>();
        int start = 1;   // must begin from 1, not arr[0]

        int i = 0;
        while (missing.size() < k) {

            if (i < arr.length && arr[i] == start) {
                // number exists in array → move to next array element
                i++;
            } else {
                // number is missing → add it
                missing.add(start);
            }

            start++;
        }

        return missing.get(k - 1);  // list is 0‑indexed
    }
}