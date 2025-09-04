package lists;

import model.Veiculo;
import java.util.List;
import java.util.ArrayList;

public class VeiculoLIST {
    private static List<Veiculo> listaVeiculos = new ArrayList<>();
    
    public void addVeiculo(Veiculo veiculo){
        listaVeiculos.add(veiculo);
    }
    
    public List<Veiculo> listarVeiculos(){
        return listaVeiculos;
        }
    
    public Veiculo buscarPlaca(String placa){
        for (Veiculo v : listaVeiculos){
            if(v.getPlaca().equals(placa)){
                return v;
            }
        }
        return null;
    }
    
        public void atualizar(Veiculo veiculoAtualizado) {
        Veiculo veiculoExistente = buscarPlaca(veiculoAtualizado.getPlaca());
        if (veiculoExistente != null) {
            int index = listaVeiculos.indexOf(veiculoExistente);
            listaVeiculos.set(index, veiculoAtualizado);
        }
    }
        
        public void remover(String placa){
            Veiculo veiculo = buscarPlaca(placa);
            if(veiculo != null){
                listaVeiculos.remove(veiculo);
            }
        }
}
