function isOneBitCharacter(bits: number[]): boolean {

    let i:number=0;
    let flag:boolean =false;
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