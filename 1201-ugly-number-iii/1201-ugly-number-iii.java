class Solution {
    public long gcd(long a, long b) {
        if(a==0) return b;
        if(b==0) return a;
        if(b>a) return gcd(a, b%a);
        return gcd(b, a % b);
    }
    public long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
    public long function(long n, long a, long b, long c){
        long res = 0;
        res += n/a;
        res += n/b;
        res += n/c;
        long ab = lcm(a,b), bc = lcm(b, c), ac = lcm(c, a), abc = lcm(ab, c);
        if(ab<=n){
            res -= n/ab;
        }
        if(bc<=n){
            res -= n/bc;
        }
        if(ac<=n){
            res -= n/ac;
        }
        if(abc<=n){
            res += n/abc;
        }
        return res;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long min = (long) n*Math.min(a, Math.min(b, c));
        long l = 2, h = min, mid, ans = min;
        while(l<=h){
            mid = l+(h-l)/2;
            long res = function(mid, (long)a, (long)b, (long)c);
            if(res>=n){
                ans = mid;
                h = mid-1;
            }
            else{
                l = mid+1;
            }
        }
        return (int)ans;
    }
}