class Solution {
    public int[] plusOne(int[] digits) {
        int len = digits.length;
        int carry = 0, digit = 0, sum = 0;

        digits[len-1]++;
        for(int i=len-1; i>=0; i--){
            sum = carry + digits[i];
            carry = sum / 10;
            digits[i] = sum % 10;
        }

        if(carry == 0)
            return digits;

        int[] res = new int[len+1];
        res[0]=carry;
        for(int i=0; i<len; i++){
            res[i+1] = digits[i];
        }
        return res;
    }
}
