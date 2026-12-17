
class Solution {

    public int integerReplacement(int n) {
        return solve((long)n);
    }

    public int solve(long n) {

        // Base case
        if(n == 1) {
            return 0;
        }

        // Even number
        if(n % 2 == 0) {
            return 1 + solve(n / 2);
        }

        // Odd number: try both choices
        return 1 + Math.min(
            solve(n - 1),
            solve(n + 1)
        );
    }
}
