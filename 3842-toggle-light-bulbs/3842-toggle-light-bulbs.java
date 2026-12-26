class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        Set<Integer> set = new TreeSet<>();
        for (int i = 0; i < n; i++) {
            if (!set.contains(bulbs.get(i))) {
                set.add(bulbs.get(i));
            } else {
                set.remove(bulbs.get(i));
            }
        }
        List<Integer> list = new ArrayList<>(set);
        return list;
    }
}