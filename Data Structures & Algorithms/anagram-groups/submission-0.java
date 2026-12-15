class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] cs = s.toCharArray();
            Arrays.sort(cs);

            if (!map.containsKey(String.valueOf(cs))) {
                map.put(String.valueOf(cs), new ArrayList<String>());
            }
            map.get(String.valueOf(cs)).add(s);
        }

        return new ArrayList<List<String>>(map.values());
    }
}
