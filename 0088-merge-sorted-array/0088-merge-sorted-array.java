class Solution {
        public static int copyrestElements(int[]nums,int[]result,int pointer,int size,int index){
         while(pointer<size){
             result[index]=nums[pointer];
                pointer++;
                index++;
            }
            return index;
        }
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[]result = new int[m+n];

        int index=0, a =0, b=0;


        while(a!=m && b!=n){
            if(nums1[a]<=nums2[b]){
                result[index]=nums1[a];
                a++;
                
            }else{
                result[index]=nums2[b];
                b++;
                
            }
            index++;
        }
        index=copyrestElements(nums1,result,a,m,index);
        copyrestElements(nums2,result,b,n,index);
        
        for(int i=0;i<result.length;i++){
            nums1[i]=result[i];
        }
    }
}
