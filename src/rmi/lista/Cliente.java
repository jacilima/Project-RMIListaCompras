package rmi.lista;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class Cliente {
    public static void main(String[] args) {
        try {
            String servidorHost = "localhost"; // ou IP do servidor
            Registry registry = LocateRegistry.getRegistry(servidorHost, 1099);
            ListaDeCompras lista = (ListaDeCompras) registry.lookup("ListaDeCompras");

            lista.adicionarItem("Arroz", 5.0, 2);
            lista.adicionarItem("Feijão", 7.0, 1);
            lista.adicionarItem("açucar", 10.0, 5);

            List<String> itens = lista.listarItens();
            itens.forEach(System.out::println);

            System.out.println("Total: R$" + lista.calcularTotal());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
