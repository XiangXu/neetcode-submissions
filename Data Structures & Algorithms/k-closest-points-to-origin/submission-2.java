class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(b[0], a[0]));
        for(int[] p : points) {
            int dist = p[0] * p[0] + p[1] * p[1];
            pq.offer(new int[]{dist, p[0], p[1]});
            if(pq.size() > k) {
                pq.poll();
            }
        }

        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            int[] e = pq.poll();
            result[i] = new int[]{e[1], e[2]};
        }
        return result;
    }
}
