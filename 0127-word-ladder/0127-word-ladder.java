class Pair{
    String s;
    int count;
    Pair(String s, int count){
        this.s = s;
        this.count = count;
    }
}
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        int n = beginWord.length();
        Queue<Pair> q = new LinkedList<>();
        Set<String> set = new HashSet<>(wordList);
        set.remove(beginWord);
        q.add(new Pair(beginWord, 1));
        while(!q.isEmpty()){
            Pair p = q.remove();
            String s = p.s;
            StringBuilder sb = new StringBuilder(s);
            if(s.equals(endWord)) return p.count;
            for(int idx=0; idx<n; idx++){
                char original = sb.charAt(idx);
                for(int i =0; i<26; i++){
                    char ch = (char)('a'+i);
                    if (ch == original) continue;
                    sb.setCharAt(idx, ch);
                    String newWord = sb.toString();
                    if(set.contains(newWord)){
                        q.add(new Pair(newWord, p.count+1));
                        set.remove(newWord);
                    }
                }
                sb.setCharAt(idx, original);
            }
        }
        return 0;
    }
}