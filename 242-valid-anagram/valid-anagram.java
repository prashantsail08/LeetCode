class Solution {
    public boolean isAnagram(String s, String t) {
        s = s.replaceAll("\\s","").toLowerCase();
        t = t.replaceAll("\\s","").toLowerCase();

        if(s.length() != t.length()){
            return false;
        }
//we will increment for s and decrement for t.
        int charCounts[]  = new int[26];
        for(int i=0; i< s.length(); i++){
            charCounts[s.charAt(i) - 'a']++;
            charCounts[t.charAt(i) - 'a']--;
        }
//  if all counts return to zero they are anagram
        for(int count : charCounts){
            if(count !=0){
                return false;
            }
        }
        return true;
    }
}