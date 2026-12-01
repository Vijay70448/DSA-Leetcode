function countDigits(num: number): number {

    let ans:number=0;
    let a:number=num;
    while(num>0){
        let b:number= num%10;
        if(a%b===0){
            ans++;
        }
        num=Math.floor(num/10);
    }
    return ans;
    
};