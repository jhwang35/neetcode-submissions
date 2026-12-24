class Solution {
    public boolean isAnagram(String s, String t) {
        // hashmap to store character occurence 

        if(s.length() != t.length()){
            return false;
        }
        
        s.toLowerCase();
        t.toLowerCase();

        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++){
            char sCurr = s.charAt(i);
            char tCurr = t.charAt(i);

            map1.put(sCurr, map1.getOrDefault(sCurr,0) + 1);
            map2.put(tCurr, map2.getOrDefault(tCurr,0) + 1); 
        }

        return map1.equals(map2);

    }
}
