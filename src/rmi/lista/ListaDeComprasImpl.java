package rmi.lista;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

public class ListaDeComprasImpl extends UnicastRemoteObject implements ListaDeCompras {
    private static final long serialVersionUID = 1L; // ← ADICIONE ISTO

    private List<String> itens = new ArrayList<>();
    private double total = 0;

    protected ListaDeComprasImpl() throws RemoteException {
        super();
    }

    @Override
    public synchronized void adicionarItem(String nome, double preco, int quantidade) throws RemoteException {
        itens.add(nome + " - " + quantidade + "x - R$" + preco);
        total += preco * quantidade;
    }

    @Override
    public List<String> listarItens() throws RemoteException {
        return new ArrayList<>(itens);
    }

    @Override
    public double calcularTotal() throws RemoteException {
        return total;
    }
}
