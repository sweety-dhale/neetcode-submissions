class Solution {
    public int getSum(int a, int b) {
        int carry = 0, a_bit = 0, b_bit = 0, sum = 0, curr_bit = 0;

        for(int i=0; i<32; i++){
            a_bit = (a >> i) & 1;
            b_bit = (b >> i) & 1;

            curr_bit = a_bit ^ b_bit ^ carry;
            carry = (a_bit & b_bit) | (carry & (a_bit ^ b_bit));
            if(curr_bit != 0){
                sum |= (1 << i);
            }
        }

        return sum;
    }
}
