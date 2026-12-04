class Solution {
    public String reverseWords(String s) {
        s=s.strip();
        String[] ch = s.split("\\s+");

        StringBuilder ga = new StringBuilder();

        for(int i = ch.length-1; i >= 0; i--) {
            ga.append(ch[i]);

            if(i > 0) {
                ga.append(" ");
            }
        }

        return ga.toString();
    }
}