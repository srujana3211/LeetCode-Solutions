class Solution {
    public long findPermutationDifference(String s, String t) {
        int i, n = s.length();
        long ans = 0;
        Map<Character, List<Integer>> map = new HashMap<>();
        char ch;
        int arr[] = new int[26];
        for(i=0; i<n; i++){
            ch = s.charAt(i);
            if(!map.containsKey(ch)){
                map.put(ch, new ArrayList<>());
            }
            map.get(ch).add(i);
        }
        for(i=0; i<n; i++){
            ch = t.charAt(i);
            ans += Math.abs(map.get(ch).get(arr[ch-'a'])-i);
            arr[ch-'a']++;
        }
        return ans;
    }
}