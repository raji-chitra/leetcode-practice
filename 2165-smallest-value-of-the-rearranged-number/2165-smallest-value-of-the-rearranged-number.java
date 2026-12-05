class Solution {
    public long smallestNumber(long num) {
        ArrayList<Integer>list=new ArrayList<>();
        boolean neg=num<0;
        num=Math.abs(num);
        while(num>0)
        {
            int temp=(int)(num%10);
            list.add(temp);
            num=num/10;
        }
        Collections.sort(list);
        if(neg)
        {
            Collections.reverse(list);
        }
        else{
            for(int i=0;i<list.size();i++)
            {
                if(list.get(i)!=0)
                {
                    int temp=list.get(i);
                    list.set(i,list.get(0));
                    list.set(0,temp);
                    break;

                }
            }
        }
        long res=0;
        for(int digit:list)
        {
            res=res*10+digit;
        }
        return neg?-res:res;
        
    }
}