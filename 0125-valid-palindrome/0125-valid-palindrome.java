class Solution {
    public boolean isPalindrome(String s) {
        if(s==" ")return true;
        StringBuilder st=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
             st.append(Character.toLowerCase(s.charAt(i)));
            }
        }
        for(int i=0;i<st.length()/2;i++){
            if(st.charAt(i)!=st.charAt(st.length()-i-1)){
                return false;
            }
        }
        return true;
    }
}