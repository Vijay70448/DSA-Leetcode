class Solution {
public:
    bool isOneBitCharacter(vector<int>& bits) {

        int i=0;
        bool flag=false;
        while(i<bits.size()){

            if(i==bits.size()-1 && bits[i]==0){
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
};