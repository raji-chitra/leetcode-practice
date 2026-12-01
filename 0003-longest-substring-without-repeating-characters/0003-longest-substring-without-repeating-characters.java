class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int max=0;
        int len=0;
        HashSet<Character>set=new HashSet<>();
        for(int right=0;right<s.length();right++)
        {
            char ch=s.charAt(right);
           
            while(set.contains(ch))
            {
                set.remove(s.charAt(left));
                left++;
            }
        set.add(ch);
        len=right-left+1;
        if(len>max)
        {
            max=len;
        }
            


        }
        return max;
    }
}
