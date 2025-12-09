package rmi.lista;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Servidor {
    public static void main(String[] args) {
        try {
            ListaDeCompras lista = new ListaDeComprasImpl();
            // Cria registry embutido na porta 1099 (não precisa rodar rmiregistry separado)
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("ListaDeCompras", lista);
            System.out.println("Servidor RMI rodando e objeto 'ListaDeCompras' registrado na porta 1099.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
