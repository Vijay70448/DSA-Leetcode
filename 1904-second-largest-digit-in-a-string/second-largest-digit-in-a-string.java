class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                set.add(Character.getNumericValue(s.charAt(i)));
            }
        }
       // Collections.sort(set);
        if(set.size()<=1){
            return -1;
        }
        ArrayList<Integer> list=new ArrayList<>(set);
        Collections.sort(list);
        return list.get(list.size()-2);
        
    }
}