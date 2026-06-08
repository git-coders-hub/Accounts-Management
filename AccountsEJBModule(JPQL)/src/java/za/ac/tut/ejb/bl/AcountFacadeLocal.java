/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package za.ac.tut.ejb.bl;

import java.util.List;
import javax.ejb.Local;
import za.ac.tut.entities.Acount;

/**
 *
 * @author Lenovo
 */
@Local
public interface AcountFacadeLocal {

    void create(Acount acount);

    void edit(Acount acount);

    void remove(Acount acount);

    Acount find(Object id);

    List<Acount> findAll();

    List<Acount> findRange(int[] range);

    int count();
    
    Acount findAccountByName(String name, String surname);
    
    List<Acount> findAcountBalanceRange(Double amount);
    
    
}
