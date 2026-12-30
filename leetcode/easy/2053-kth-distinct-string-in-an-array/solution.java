import java.util.ArrayList;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        ArrayList<String> seen = new ArrayList<>();
        ArrayList<String> unique = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (!seen.contains(arr[i])) {
                seen.add(arr[i]);
                unique.add(arr[i]);
            } else {
                unique.remove(arr[i]);
            }
        }

        if (k > unique.size()) {
            return "";
        }
        return unique.get(k - 1);
    }
}
