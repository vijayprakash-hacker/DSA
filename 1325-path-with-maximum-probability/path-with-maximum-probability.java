
class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {
        ArrayList<ArrayList<double[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double wt = succProb[i];

            adj.get(u).add(new double[]{v, wt});
            adj.get(v).add(new double[]{u, wt});
        }

        double[] maxProb = new double[n];

        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> 
                Double.compare(b[1], a[1]));

        maxProb[start] = 1.0;

        pq.add(new double[]{start, 1.0});
        while (!pq.isEmpty()) {
            double[] curr = pq.poll();
            int node = (int) curr[0];
            double prob = curr[1];

            if (node == end) {
                return prob;
            }

            if (prob < maxProb[node]) continue;
            for (double[] neighbor : adj.get(node)) {
                int adjNode = (int) neighbor[0];
                double edgeProb = neighbor[1];
                double newProb = prob * edgeProb;

                if (newProb > maxProb[adjNode]) {
                    maxProb[adjNode] = newProb;
                    pq.add(new double[]{adjNode, newProb});
                }
            }
        }

        return 0.0;
    }
}
