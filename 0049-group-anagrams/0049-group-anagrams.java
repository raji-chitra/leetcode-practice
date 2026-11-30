class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>>r=new ArrayList<>();
        HashMap<String,List<String>>map=new HashMap<>();
        for(String s:strs)
        {
            char[] str=s.toCharArray();
            Arrays.sort(str);
            String neww=new String(str);
             if(!map.containsKey(neww))
             {
                map.put(neww,new ArrayList<>());
             }
             map.get(neww).add(s);

        }
        for(List<String>res:map.values())
        {
            r.add(res);
        }
        return r;
        
    }
}