class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> answer = new ArrayList<>();
        int targetIdx = 0;

        for (int i = 1; i <= n && targetIdx < target.length; i++) {
            answer.add("Push");
            
            if (i == target[targetIdx]) {
                targetIdx++;
            } else {
                answer.add("Pop");
            }
        }

        return answer;
    }
}
