class Solution {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();

        int num = n;
        while(seen.add(num) && num != 1){
            int sumOfSquares = 0;
            // int t = num;
            while(num>0){
                int d = num%10;
                num /= 10;
                sumOfSquares += d*d;
            }
            // System.out.println("N: " + t + "-> SOS: " + sumOfSquares);
            num = sumOfSquares;
        }
        return num == 1 ? true : false;
    }
}
