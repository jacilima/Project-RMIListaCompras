package rmi.lista;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface ListaDeCompras extends Remote {
    void adicionarItem(String nome, double preco, int quantidade) throws RemoteException;
    List<String> listarItens() throws RemoteException;
    double calcularTotal() throws RemoteException;
}
 