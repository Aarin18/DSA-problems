class Solution {
    public void solve(int cp, int target, ArrayList<Integer> temp, int[] arr, List<List<Integer>> ans, int n){
        if(target == 0){
            ans.add(new ArrayList<>(temp));
        }

        for(int i = cp; i < n; i++){
            if(cp != i && arr[i] == arr[i - 1]) continue;
            if(arr[i] > target) break;
            temp.add(arr[i]);
            solve(i + 1, target - arr[i], temp, arr, ans, n);
            temp.remove(temp.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int n = candidates.length;

        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        solve(0, target, new ArrayList<>(), candidates,ans, n);
        return ans;
    }
}