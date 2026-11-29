import java.math.BigInteger;
class Solution {
    public int countValidStrings(int n, int k) {
     BigInteger a=BigInteger.valueOf(26).modPow(BigInteger.valueOf(k),BigInteger.valueOf(1000000007));
     BigInteger b=BigInteger.valueOf(25).modPow(BigInteger.valueOf(n-k),BigInteger.valueOf(1000000007));
     return ((a.multiply(b)).mod(BigInteger.valueOf(1000000007))).intValue();
    }
}
