class Solution {
    private final int[][] factors = {
        {0,0,0,0}, {0,0,0,0}, {1,0,0,0},
        {0,1,0,0}, {2,0,0,0}, {0,0,1,0},
        {1,1,0,0}, {0,0,0,1}, {3,0,0,0},
        {0,2,0,0}
    };

    public String smallestNumber(String num, long t) {
        int[] primes = {2, 3, 5, 7};
        int[] need = new int[4];

        for (int i = 0; i < 4; i++) {
            while (t % primes[i] == 0) {
                need[i]++;
                t /= primes[i];
            }
        }

        if (t != 1) return "-1";

        int n = num.length();
        int[] remaining = need.clone();
        int firstZero = n;

        for (int i = 0; i < n; i++) {
            int d = num.charAt(i) - '0';

            if (d == 0 && firstZero == n)
                firstZero = i;

            for (int j = 0; j < 4; j++)
                remaining[j] -= factors[d][j];
        }

        if (firstZero == n && build(remaining).isEmpty())
            return num;

        for (int i = n - 1; i >= 0; i--) {
            int d = num.charAt(i) - '0';

            for (int j = 0; j < 4; j++)
                remaining[j] += factors[d][j];

            if (i > firstZero) continue;

            for (int next = d + 1; next <= 9; next++) {
                int[] req = remaining.clone();

                for (int j = 0; j < 4; j++)
                    req[j] -= factors[next][j];

                String suffix = build(req);
                int slots = n - i - 1;

                if (suffix.length() <= slots) {
                    return num.substring(0, i)
                        + next
                        + "1".repeat(slots - suffix.length())
                        + suffix;
                }
            }
        }

        String suffix = build(need);
        int length = Math.max(n + 1, suffix.length());

        return "1".repeat(length - suffix.length()) + suffix;
    }

    private String build(int[] req) {
        int a = Math.max(0, req[0]);
        int b = Math.max(0, req[1]);
        int c = Math.max(0, req[2]);
        int d = Math.max(0, req[3]);

        int[] count = new int[10];

        count[8] = a / 3;
        a %= 3;

        count[9] = b / 2;
        b %= 2;

        if (a > 0 && b > 0) {
            count[6]++;
            a--;
            b--;
        }

        count[4] = a / 2;
        count[2] = a % 2;
        count[3] = b;
        count[5] = c;
        count[7] = d;

        StringBuilder sb = new StringBuilder();

        for (int i = 2; i <= 9; i++) {
            for (int j = 0; j < count[i]; j++)
                sb.append(i);
        }

        return sb.toString();
    }
}