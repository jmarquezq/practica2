package sportCenterSolutions;

import java.util.ArrayList;
import java.util.List;

public class Generica<T> {
	
    private List<T> elementos;
    
    public Generica() {
        this.elementos = new ArrayList<>();
    }

    public void agregar(T elemento) {
        this.elementos.add(elemento);
    }

    public List<T> obtenerTodos() {
        return this.elementos;
    }

    public int contar() {
        return this.elementos.size();
    }

    public T obtenerPorIndice(int indice) {
        if (indice >= 0 && indice < elementos.size()) {
            return elementos.get(indice);
        }
        return null;
    }

    @Override
    public String toString() {
        return "Listado Genérico [Total de elementos=" + elementos.size() + "]";
    }
}
