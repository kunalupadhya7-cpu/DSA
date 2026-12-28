class Solution {
    public int minLights(int[] lights) {
        // Intuition: only store where a range starts and ends
        int n = lights.length;
        int[] diff = new int[n+1];
        for(int i = 0; i < n; i++) {
            int v = lights[i];
            if(v == 0) continue;
            diff[Math.max(0, i-v)]++;
            diff[Math.min(n, i+v+1)]--;
        }

        int r = 0;
        // Bulbs lighting the current position
        int active = 0;
        // First position after our last added bulb
        int covered = 0;
        for(int i = 0; i < n; i++) {
            active += diff[i];
            if(active > 0 || i < covered) continue;
            r++;
            covered = i+3;
        }
        return r;
    }
}