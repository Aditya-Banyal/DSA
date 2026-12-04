class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer>mp=new HashMap<>();
        for(char ch:s.toCharArray()){
            if(!mp.containsKey(ch)){
                mp.put(ch,1);
            }
            else{
                mp.put(ch,mp.get(ch)+1);
            }
        }
        for(char ch:t.toCharArray()){
            if(mp.containsKey(ch)){
                mp.put(ch,mp.get(ch)-1);
            }
            else{
                return false;
            }
        }
        for(Map.Entry<Character,Integer>e : mp.entrySet()){
            if(e.getValue()!=0)return false;
        }
        return true;
    }
}