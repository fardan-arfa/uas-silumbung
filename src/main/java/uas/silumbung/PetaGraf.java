package uas.silumbung;

import java.util.*;

public class PetaGraf {
    private static class Edge {
        final int to;
        final int weight;
        Edge(int to, int weight) { this.to = to; this.weight = weight; }
    }

    private final String[] simpul;
    private final List<List<Edge>> adj = new ArrayList<>();

    public PetaGraf(String[] simpul) {
        this.simpul = simpul;
        for (int i = 0; i < simpul.length; i++) adj.add(new ArrayList<>());
    }

    public int indexOf(String nama) {
        for (int i = 0; i < simpul.length; i++) {
            if (simpul[i].equalsIgnoreCase(nama)) return i;
        }
        return -1;
    }

    public void tambahJalan(String a, String b, int jarak) {
        int u = indexOf(a), v = indexOf(b);
        if (u < 0 || v < 0) return;
        adj.get(u).add(new Edge(v, jarak));
        adj.get(v).add(new Edge(u, jarak));
    }

    public List<String> bfs(String start) {
        int s = indexOf(start);
        List<String> hasil = new ArrayList<>();
        if (s < 0) return hasil;

        boolean[] visited = new boolean[simpul.length];
        Queue<Integer> q = new ArrayDeque<>();
        visited[s] = true;
        q.offer(s);

        while (!q.isEmpty()) {
            int u = q.poll();
            hasil.add(simpul[u]);
            for (Edge e : adj.get(u)) {
                if (!visited[e.to]) {
                    visited[e.to] = true;
                    q.offer(e.to);
                }
            }
        }
        return hasil;
    }

    public void ruteTerpendek(String asal, String tujuan) {
        int s = indexOf(asal), t = indexOf(tujuan);
        if (s < 0 || t < 0) {
            System.out.println("Simpul tidak ditemukan.");
            return;
        }

        int n = simpul.length;
        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] done = new boolean[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[s] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{s, 0});

        while (!pq.isEmpty()) {
            int u = pq.poll()[0];
            if (done[u]) continue;
            done[u] = true;
            if (u == t) break;

            for (Edge e : adj.get(u)) {
                if (dist[u] != Integer.MAX_VALUE && dist[u] + e.weight < dist[e.to]) {
                    dist[e.to] = dist[u] + e.weight;
                    prev[e.to] = u;
                    pq.offer(new int[]{e.to, dist[e.to]});
                }
            }
        }

        if (dist[t] == Integer.MAX_VALUE) {
            System.out.println("Tidak ada rute terhubung dari " + asal + " ke " + tujuan);
            return;
        }

        List<String> jalur = new ArrayList<>();
        for (int curr = t; curr != -1; curr = prev[curr]) jalur.add(simpul[curr]);
        Collections.reverse(jalur);

        System.out.println("Rute terpendek (" + dist[t] + " km): " + String.join(" -> ", jalur));
    }
}