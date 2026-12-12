class Solution {
    public int reverseBits(int n) {
        long sum = 0;
        for(int i=0;i<32;i++){
            int bit = (n >>> i) & 1;
            sum += Math.pow(2,(31-i))*bit;
        }
        return (int)sum;
    }
}
