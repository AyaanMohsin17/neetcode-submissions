class Solution {
    public char findTheDifference(String s, String t) {
        int ans=0;
        for(char sl:s.toCharArray()){
            ans^=(int)(sl);
        }
        for(char s2:t.toCharArray()){
            ans^=(int)(s2);
        }
        return (char)ans;
    }
}