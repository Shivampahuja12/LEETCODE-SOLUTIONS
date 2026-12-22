class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        bt(candidates, target, res, 0, new ArrayList<>());
        return res;
    }

    public void bt(int[] candidates, int target, List<List<Integer>> res, int start, List<Integer> path) {
        if (target == 0) {
            res.add(new ArrayList<>(path));
            return;
        }
        if (target < 0) {
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            path.add(candidates[i]);
            bt(candidates, target - candidates[i], res, i, path);
            path.remove(path.size() - 1);
        }
    }
}