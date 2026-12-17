class Solution {
    public boolean isAnagram(String s, String t) {
    
        if(s.length() != t.length()) return false;

        char[] t1 = s.toCharArray();
        char[] t2 = t.toCharArray();

        Map<Character, Integer> lista = new HashMap<>();

        for(int i = 0; i < t1.length; i++){
            lista.put(t1[i], lista.getOrDefault(t1[i], 0) + 1);
        }

        for(int j = 0; j < t2.length; j++){
            if(!lista.containsKey(t2[j]) || lista.get(t2[j]) == 0){
                return false;
            }
            lista.put(t2[j], lista.get(t2[j]) - 1);
        }

        return true;
        
    }
}
