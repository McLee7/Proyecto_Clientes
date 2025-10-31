package org.example.manager;

import org.example.entity.Cliente;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import java.util.List;

//Clase que gestiona todas las operaciones CRUD
public class ClienteManager {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("clientesPU");


    public void anadir(Cliente cliente) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(cliente);
        em.getTransaction().commit();
        em.close();
    }


    public List<Cliente> listar() {
        EntityManager em = emf.createEntityManager();
        List<Cliente> clientes = em.createQuery("SELECT c FROM Cliente c", Cliente.class).getResultList();
        em.close();
        return clientes;
    }

    public Cliente buscarPorId(int id) {
        EntityManager em = emf.createEntityManager();
        Cliente cliente = em.find(Cliente.class, id);
        em.close();
        return cliente;
    }

    public List<Cliente> buscarPorCiudad(String ciudad) {
        EntityManager em = emf.createEntityManager();
        List<Cliente> clientes = null;
        try {
            //// Consulta JPQL con parámetro nombrado
            Query q = em.createQuery("SELECT c FROM Cliente c WHERE c.ciudad = :ciudad");
            q.setParameter("ciudad", ciudad);
            clientes = q.getResultList();

            // Muestra los resultados (si existen)
            if (clientes.isEmpty()) {
                System.out.println("No se encontraron clientes en la ciudad: " + ciudad);
            } else {
                for (Cliente c : clientes) {
                    System.out.println(c);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return clientes;
    }

    public void actualizar(Cliente cliente) {
        EntityManager em =emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(cliente);
        em.getTransaction().commit();
        em.close();
    }

    public void borrar(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Cliente cliente = em.find(Cliente.class,id);
        if (cliente!= null)em.remove(cliente);
        em.getTransaction().commit();
        em.close();


    }
}
