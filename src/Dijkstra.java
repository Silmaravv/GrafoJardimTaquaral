import java.util.*;

public class Dijkstra {

    public static Map<Vertice, Integer> calcular(Grafo grafo, Vertice origem, Map<Vertice, Vertice> antecessores) {
        Map<Vertice, Integer> distancias = new HashMap<>();
        Set<Vertice> visitados = new HashSet<>();
        PriorityQueue<Vertice> fila = new PriorityQueue<>(Comparator.comparingInt(distancias::get));

        for (Vertice v : grafo.getVertices().values()) {
            distancias.put(v, Integer.MAX_VALUE);
        }
        distancias.put(origem, 0);
        fila.add(origem);

        while (!fila.isEmpty()) {
            Vertice atual = fila.poll();
            if (!visitados.add(atual)) continue;

            for (Map.Entry<Vertice, Integer> vizinho : atual.getVizinhos().entrySet()) {
                Vertice destino = vizinho.getKey();
                int novaDist = distancias.get(atual) + vizinho.getValue();

                if (novaDist < distancias.get(destino)) {
                    distancias.put(destino, novaDist);
                    antecessores.put(destino, atual);
                    fila.add(destino);
                }
            }
        }

        return distancias;

    }

    public  static  List<Vertice> obterCaminho(Vertice origem, Vertice destino, Map<Vertice, Vertice> antecessores){
        List<Vertice> caminho = new ArrayList<>();
    }

}


