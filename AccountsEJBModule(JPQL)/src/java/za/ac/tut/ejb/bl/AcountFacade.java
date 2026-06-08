/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.ejb.bl;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import za.ac.tut.entities.Acount;

/**
 *
 * @author Lenovo
 */
@Stateless
public class AcountFacade extends AbstractFacade<Acount> implements AcountFacadeLocal {

    @PersistenceContext(unitName = "AccountsEJBModule_JPQL_PU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public AcountFacade() {
        super(Acount.class);
    }

    @Override
    public Acount findAccountByName(String name, String surname) {
        Query query = em.createQuery("SELECT s FROM Acount s WHERE s.aHolder.name = :name AND s.aHolder.surname = :surname");
        query.setParameter("name", name);
        query.setParameter("surname", surname);
        Acount ac = (Acount)query.getSingleResult();
        return ac;
    }

    @Override
    public List<Acount> findAcountBalanceRange(Double amount) {
        Query query = em.createQuery("SELECT s FROM Acount s WHERE s.balance >= :setAmount");
        query.setParameter("setAmount", amount);
        List<Acount> list = (List<Acount>)query.getResultList();
        return list;
    }
    
}
