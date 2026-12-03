/**
 * @param {number[]} bits
 * @return {boolean}
 */
var isOneBitCharacter = function(bits) {

    let i=0;
    let flag=false;
    while(i<bits.length){

        if(bits[i]==0&&i==bits.length-1){
            flag=true;
        }
        if(bits[i]==0){
            i++;
        }
        else{
            i+=2;
        }
    }

    return flag;
    
};