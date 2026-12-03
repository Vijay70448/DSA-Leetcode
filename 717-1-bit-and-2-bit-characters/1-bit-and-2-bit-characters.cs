public class Solution {
    public bool IsOneBitCharacter(int[] bits) {

        int i=0;
        bool flag=false;
        while(i<bits.Length){

            if(i==bits.Length-1 && bits[i]==0){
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