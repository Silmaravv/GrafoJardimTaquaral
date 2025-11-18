import java.util.HashMap;
import java.util.Map;

public class Vertice {

    private String nome;
    private Map<Vertice, Integer> vizinhos;


    public Vertice (String nome){
        this.nome = nome;
        this.vizinhos = new HashMap<>();
    }

    public String getNome(){

        return nome;
    }

    public Map<Vertice, Integer> getVizinhos(){
        return vizinhos;
    }

    public void adicionarVizinho(Vertice destino, int distancia){
        vizinhos.put(destino,distancia);
    }

    @Override
    public String toString(){
        return nome;
    }

}
