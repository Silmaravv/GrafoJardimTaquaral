import java.util.HashMap;
import java.util.Map;

public class Grafo {

    private Map<String, Vertice> vertices;

    public Grafo(){
        this.vertices = new HashMap<>();
    }

    public void adicionaVertice(String nome){
        vertices.putIfAbsent(nome, new Vertice(nome));
    }

    public void  adicionaAresta(int peso, String origem, String destino){
        Vertice v1 = vertices.get(origem);
        Vertice v2 = vertices.get(destino);

        if (v1 != null && v2 !=null){
            v1.adicionarVizinho(v2, peso);
        }
    }

    public Vertice getVertice(String nome){
        return vertices.get(nome);
    }

    public  Map<String, Vertice> getVertices(){
        return vertices;
    }
}
