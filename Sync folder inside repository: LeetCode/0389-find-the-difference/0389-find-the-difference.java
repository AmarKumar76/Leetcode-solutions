class Solution {
    public char findTheDifference(String s, String t) {
        // HashMap<Character,Integer> mpp = new HashMap<>();
        
        // for(int i=0;i<s.length();i++){
        //     mpp.put(s.charAt(i), mpp.getOrDefault(s.charAt(i), 0) + 1);
        // }
        // for(int i=0;i<t.length();i++){
        // mpp.put(t.charAt(i), mpp.getOrDefault(t.charAt(i), 0) -1);
        
        // if(mpp.get(t.charAt(i))<0){
        //     return t.charAt(i);
        // }
        // }
        // return ' ';
        //second approach
    
        char result = 0;
        for(int i=0;i<s.length();i++){
            result^= s.charAt(i);
        }
        for(int i=0;i<t.length();i++){
            result^= t.charAt(i);
        }
        return result;
    }
}