class Solution {
    public String kthDistinct(String[] arr, int k) {
       ArrayList<String> unique = new ArrayList<>();
        for(int i=0; i < arr.length; i++){
            if(!unique.contains(arr[i]))
                unique.add(arr[i]);
            else {
                unique.remove(arr[i]);
            }
        }
             if(k > unique.size())
                 return "";
             else {
        return unique.get(k-1);
             }
    }
}