class Solution {
    int rank[];
    int parent[];
    public int find(int i){
        if(i==parent[i]) return i;
        return parent[i] = find(parent[i]);
    }
    public boolean union(int u, int v){
        int upar = find(u), vpar = find(v);
        if(upar==vpar) return true;
        if(rank[upar]<rank[vpar]){
            parent[upar] = vpar;
        }
        else if(rank[upar]>rank[vpar]){
            parent[upar] = vpar;
        }
        else{
            rank[vpar]++;
            parent[upar] = vpar;
        }
        return false;
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int i, n =s.length(), upar, vpar;
        rank = new int[n];
        parent = new int[n];
        for(i=0; i<n; i++){
            parent[i] = i;
        }
        for(i=0; i<pairs.size(); i++){
            int u = pairs.get(i).get(0), v = pairs.get(i).get(1);
            union(u,v);
        }
        Map<Integer, List<Integer>> hm = new HashMap<>();
        Map<Integer, List<Integer>> hm1 = new HashMap<>();
        for(i=0; i<n; i++){
            find(i);
            if(hm.containsKey(parent[i])){
                hm.get(parent[i]).add(i);
                hm1.get(parent[i]).add(i);
            }
            else{
                hm.put(parent[i], new ArrayList<>());
                hm1.put(parent[i], new ArrayList<>());
                hm.get(parent[i]).add(i);
                hm1.get(parent[i]).add(i);
            }
        }
        for(Map.Entry<Integer, List<Integer>> map : hm.entrySet()){
            int key = map.getKey();
            List<Integer> list = map.getValue();
            Collections.sort(list, (a,b)->{
                return s.charAt(a)-s.charAt(b);
            });
        }
        for(Map.Entry<Integer, List<Integer>> map1 : hm1.entrySet()){
            int key = map1.getKey();
            List<Integer> list = map1.getValue();
            Collections.sort(list, (a,b)->{
                return a-b;
            });
        }
        StringBuilder sb = new StringBuilder();
        char arr[] = new char[n];
        for(i=0; i<n; i++){
            if(hm.containsKey(i)){
                List<Integer> l1 = hm.get(i);
                List<Integer> l2 = hm1.get(i);
                for(int j=0; j<l1.size(); j++){
                    arr[l2.get(j)] = s.charAt(l1.get(j));
                }
            }
        }
        for(i=0; i<n; i++){
            sb.append(arr[i]);
        }
        return sb.toString();
    }
}