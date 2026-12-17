class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Long> map = Arrays.stream(nums).boxed().collect(
            Collectors.groupingBy(Function.identity(), TreeMap::new, Collectors.counting()));

        int[] is = map.keySet()
                       .stream()
                       .sorted((a, b) -> Long.compare(map.get(b), map.get(a)))
                       .limit(k)
                       .mapToInt(i -> i)
                       .toArray();

        return is;
    }
}
