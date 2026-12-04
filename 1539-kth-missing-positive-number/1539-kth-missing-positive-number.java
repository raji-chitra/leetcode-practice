class Solution {
    public int findKthPositive(int[] arr, int k) {
        ArrayList<Integer> list =new ArrayList<>();
        for(int i=0;i<arr.length;i++)
        {
            list.add(arr[i]);
        }
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=1;i<=arr.length+k;i++)
        {
            
            if(!list.contains(i))
            {
                res.add(i);
            }
            if(k==res.size())
            {
                return i;
            }
        }
        return -1;

    
}
}