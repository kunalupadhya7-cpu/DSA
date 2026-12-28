class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {

            int v = lights[i];
            if (v == 0) continue;

            int L = Math.max(0, i - v);
            int R = Math.min(n - 1, i + v);

            diff[L]++;
            diff[R + 1]--;
        }

        int lit = 0;
        boolean[] vis = new boolean[n];

        for (int i = 0; i < n; i++) {
            lit += diff[i];

            vis[i]= lit>0;
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                ans++;
                i += 2; // New light covers 3 positions
            }
        }

        return ans;
    }
}
// this is the problem i learned diff array+prefiSum approch