class Solution {
    public int minEatingSpeed(int[] piles, int h) {
     int low=1;
     int high=0;

     for(int p:piles){
        high=Math.max(high,p);
     }   
     int res = high;

     while(low<=high){
        int mid = low+(high-low)/2;

        if(hoursNeeded(piles,mid)<=h){
            res = mid;
            high=mid-1;
        }else{
            low=mid+1;
        }
     }
     return res;
    }
    private long hoursNeeded(int[]piles,int speed){
       long hours=0;
       for(int p:piles){
        hours+=(p-1)/speed+1;
       }
       return hours;
    }
}