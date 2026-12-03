class Solution {
    public boolean isOneBitCharacter(int[] bits) {

        int i=0;
        boolean flag=false;
        while(i<bits.length){

            if(i==bits.length-1 && bits[i]==0){
                flag=true;
            }
            if(bits[i]==0){
                i++;
            }
            else {
                i+=2;
            }
            
        }

        if(flag){
            return true;
        }
        return false;
        
    }
}