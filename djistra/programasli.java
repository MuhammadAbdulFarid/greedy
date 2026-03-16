public class programasli {
    static void programasli(int[][] state, int source) {
        int Node = state.length;
        int[] jarak = new int[Node];
        boolean[] titik_singgah = new boolean[Node];

        for (int i = 0; i < Node; i++) {
            jarak[i] = Integer.MAX_VALUE;
            titik_singgah[i] = false;
        }
        jarak[source] = 0;
        for (int count = 0; count < Node - 1; count++) {
            int u = jarakMinimal(jarak, titik_singgah);
            titik_singgah[u] = true;

            for (int v = 0; v < Node; v++) {
                if (!titik_singgah[v] && state[u][v] != 0 &&
                        jarak[u] != Integer.MAX_VALUE &&
                        jarak[u] + state[u][v] < jarak[v]) {
                    jarak[v] = jarak[u] + state[u][v];
                }
            }
        }
        cetaksolusi(jarak);
    }

    static int jarakMinimal(int[] jarak, boolean[] titik_singgah) {
        int min = Integer.MAX_VALUE, min_index = -1;
        for (int v = 0; v < jarak.length; v++) {
            if (!titik_singgah[v] && jarak[v] <= min) {
                min = jarak[v];
                min_index = v;
            }
        }
        return min_index;
    }

    static void cetaksolusi(int[] jarak) {
        System.out.println("titik\t\tJarak dari Sumber");
        for (int i = 0; i < jarak.length; i++) {
            System.out.println(i + "\t\t " + jarak[i]);
        }
    }

    public static void main(String[] args) {
        int[][] state = {
                { 0, 4, 0, 0, 0, 0, 0, 8, 0 },
                { 4, 0, 8, 0, 0, 0, 0, 11, 0 },
                { 0, 8, 0, 7, 0, 4, 0, 0, 2 },
                { 0, 0, 7, 0, 9, 14, 0, 0, 0 },
                { 0, 0, 0, 9, 0, 10, 0, 0, 0 },
                { 0, 0, 4, 14, 10, 0, 2, 0, 0 },
                { 0, 0, 0, 0, 0, 2, 0, 1, 6 },
                { 8, 11, 0, 0, 0, 0, 1, 0, 7 },
                { 0, 0, 2, 0, 0, 0, 6, 7, 0 }
        };
        int source = 0;
        programasli(state, source);
    }
}