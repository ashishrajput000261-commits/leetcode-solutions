class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        boolean[] illuminated = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            if (active > 0) {
                illuminated[i] = true;
            }
        }

        int additionalBulbs = 0;
        int i = 0;
        while (i < n) {
            if (!illuminated[i]) {
                additionalBulbs++;
                i += 3;
            } else {
                i++;
            }
        }

        return additionalBulbs;
    }
}