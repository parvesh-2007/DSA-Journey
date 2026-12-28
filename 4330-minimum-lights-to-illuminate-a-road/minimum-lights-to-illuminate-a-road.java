
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Greedy traversal
        int active = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            // Position already illuminated
            if (active > 0) {
                continue;
            }

            // Install bulb at i + 1
            ans++;

            int pos = Math.min(n - 1, i + 1);
            int right = Math.min(n - 1, pos + 1);

            // New bulb covers [pos - 1, right]
            diff[i + 1]++;
            diff[right + 1]--;
        }

        return ans;
    }
}
