/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.ejb.bl;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import za.ac.tut.entities.AccountHolder;

/**
 *
 * @author Lenovo
 */
@Stateless
public class AccountHolderFacade extends AbstractFacade<AccountHolder> implements AccountHolderFacadeLocal {

    @PersistenceContext(unitName = "AccountsEJBModule_JPQL_PU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public AccountHolderFacade() {
        super(AccountHolder.class);
    }
    
}
