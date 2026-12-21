class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> arr = new ArrayList<>();
        int f = 1;

        for(int i = 0; i < n; i++){
            arr.add(i + 1);

        }
        String ans = "";

        for(int i = 1; i<n; i++){
            f *= i;
        }

        k -= 1;

        while (arr.size() > 0) {
            ans += arr.get(k / f);
            arr.remove(k / f);

        k = k % f; 
        if (arr.size() > 0) {
            f = f / arr.size();
            }
        }

        return ans;
    }

}