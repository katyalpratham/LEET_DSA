class Solution {
    public int firstMatchingIndex(String s) {
        int result = -1;
        int i = 0;
        while(i < s.length()){
            if(s.charAt(i) == s.charAt(s.length()-1-i)){
                result = s.length()-i -1  ;
            }i++;
        }
        return result;
    }
    
}