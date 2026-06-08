/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package za.ac.tut.ejb.bl;

import java.util.List;
import javax.ejb.Local;
import za.ac.tut.entities.AccountHolder;

/**
 *
 * @author Lenovo
 */
@Local
public interface AccountHolderFacadeLocal {

    void create(AccountHolder accountHolder);

    void edit(AccountHolder accountHolder);

    void remove(AccountHolder accountHolder);

    AccountHolder find(Object id);

    List<AccountHolder> findAll();

    List<AccountHolder> findRange(int[] range);

    int count();
    
}
