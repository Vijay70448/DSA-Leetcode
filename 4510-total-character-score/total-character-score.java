class Solution {
    public int calculateScore(String word, String chars, int[] limits) {

        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }
            else{
                map.put(ch,1);
            }
        }
        int ans=0;
        for(int i=0;i<chars.length();i++){
            char ch=chars.charAt(i);
            if(map.containsKey(ch)){
                int a=map.get(ch);
                ans+=Math.min(a,limits[i]);
            }
        }
        return ans;

    }
}