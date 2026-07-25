class Solution {
    public int lengthOfLongestSubstring(String s) {
        //Scanner sc= new Scanner(System.in);
        HashMap<Character,Integer> hm = new HashMap<>();
        int l =0;
        int res = 0;
        for(int r =0;r<s.length();r++ ){
            if(hm.containsKey(s.charAt(r))){
                int previousindex = hm.get(s.charAt(r));
                l = Math.max(l,previousindex+1);

                hm.replace(s.charAt(r),r);
            }
            
           
            hm.put(s.charAt(r),r);

            res = Math.max(res,r-l+1);
        }
        return res;
        
    }

}