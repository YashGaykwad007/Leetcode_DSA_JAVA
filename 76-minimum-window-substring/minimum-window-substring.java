class Solution {
    static boolean IsValid(int [] ans,int [] com){
            for(int i=0;i<256;i++){
                if(com[i]>ans[i]){
                    return false;
                }  
            }
            return true;
        }
    public String minWindow(String s, String t) {
        int low = 0;
        int high = 0;
        int start =0;
        int [] ans = new int[256];
        int [] com = new int [256];
        int res = Integer.MAX_VALUE;
        for(int i = 0;i<t.length();i++){
            com[t.charAt(i)]++;
        } 
        for( high = 0;high<s.length();high++){
            ans[s.charAt(high)]++;
            while(IsValid(ans,com)){
                int currentLen = high -low+1;
                if(currentLen<res){
                    res = currentLen ;
                   start = low;
                }
                ans[s.charAt(low)]--;
                low++;
            }
        }
           if(res == Integer.MAX_VALUE){
                return "";
            }
            return s.substring(start,start+res);
    }
}