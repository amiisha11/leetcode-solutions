class Solution {
    public int subtractProductAndSum(int n) {
        int product=1;
        int sum = 0;
        int num=0;
        while(n>0){
            num = n % 10;
            sum= sum+ num;
            product = product * num;
            n = n / 10;
        }
        int Result = product - sum;
    return Result;

        
    }
}