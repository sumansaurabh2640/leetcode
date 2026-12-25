
class Solution {
    public int flipLights(int n, int presses) {
        int limit = Math.min(n, 6);
        boolean[] visited = new boolean[1 << limit];

        int answer = 0;

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            for (int i = 1; i <= limit; i++) {
                boolean on = true;

                if ((mask & 1) != 0) on = !on;
                if ((mask & 2) != 0 && i % 2 == 0) on = !on;
                if ((mask & 4) != 0 && i % 2 == 1) on = !on;
                if ((mask & 8) != 0 && i % 3 == 1) on = !on;

                if (on) {
                    state |= (1 << (i - 1));
                }
            }

            if (!visited[state]) {
                visited[state] = true;
                answer++;
            }
        }

        return answer;
    }
}
