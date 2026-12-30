class Solution {
    public boolean isAnagram(String s, String t) {
        int slength=s.length();
        int tlength=t.length();
        if(slength!=tlength){
            return false;
        }
        int freq[]=new int[26];
        for(int i=0;i<slength;i++){
            freq[s.charAt(i)-'a']++;
        }
        for(int i=0;i<tlength;i++){
            freq[t.charAt(i)-'a']--;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]!=0){
                return false;
            }
        }
        return true;
    }
}
