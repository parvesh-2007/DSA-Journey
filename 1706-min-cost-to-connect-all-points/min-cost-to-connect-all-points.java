
class Solution {
    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        boolean[] inMst = new boolean[n];

        pq.add(new int[]{0, 0});

        int sum = 0;

        while (!pq.isEmpty()) {

            int[] p = pq.poll();

            int wt = p[0];
            int node = p[1];

            if (inMst[node] == true) {
                continue;
            }

            inMst[node] = true;
            sum += wt;

            for (int i = 0; i < n; i++) {

                if (inMst[i] == false) {

                    int distance = Math.abs(points[node][0] - points[i][0])
                                 + Math.abs(points[node][1] - points[i][1]);

                    pq.offer(new int[]{distance, i});
                }
            }
        }

        return sum;
    }
}
