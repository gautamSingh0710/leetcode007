class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) {
            return false;
        }
        char sa[]=s.toCharArray();
        char ta[]=t.toCharArray();
        Arrays.sort(sa);
        Arrays.sort(ta);
        for(int i=0;i<s.length();i++){
            if(sa[i]!=ta[i]){
                return false;
            }
        }

        // HashMap<Character, Integer> map = new HashMap<>();

        // for(int i = 0; i < s.length(); i++) {
        //     map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        // }

        // for(int i = 0; i < t.length(); i++) {

        //     if(!map.containsKey(t.charAt(i)) || map.get(t.charAt(i)) == 0) {
        //         return false;
        //     }

        //     map.put(t.charAt(i), map.get(t.charAt(i)) - 1);
        // }

        return true;
    }
}