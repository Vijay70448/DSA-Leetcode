class Solution {
public:
    int countDigits(int num) {

        int ans=0;
        int a =num;
        while(num>0){
            int b=num%10;
            if(a%b==0){
                ans++;
            }
            num/=10;
        }

        return ans;
        
    }
};