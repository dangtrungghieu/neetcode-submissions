class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for(Character ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for(Character ch : t.toCharArray()){
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch) - 1);
            }
            else{
                return false;
            }
        }
        for(Integer count : map.values()){
            if(count > 0){
                return false;
            }
        }
        return true;
    }
}
