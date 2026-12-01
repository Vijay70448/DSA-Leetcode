/**
 * @param {number} num
 * @return {number}
 */
var countDigits = function(num) {

    let ans=0;
    let a=num;
    while(num>0){
        let b= num%10;
        if(a%b===0){
            ans++;
        }
        num=Math.floor(num/10);
    }
    return ans;
    
};