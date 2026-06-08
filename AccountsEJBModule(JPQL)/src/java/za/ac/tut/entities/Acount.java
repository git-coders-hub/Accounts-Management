/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.entities;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author Lenovo
 */
@Entity
public class Acount implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name="Account_Number")
    private Long id;
    private String type;
    private Double balance;
    @Temporal(TemporalType.DATE)
    private Date creationDate;
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private AccountHolder aHolder;

    public Acount(Long id, String type, Double balance, Date creationDate, AccountHolder aHolder) {
        this.id = id;
        this.type = type;
        this.balance = balance;
        this.creationDate = creationDate;
        this.aHolder = aHolder;
    }

    public Acount() {
    }

    
    
    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public AccountHolder getaHolder() {
        return aHolder;
    }

    public void setaHolder(AccountHolder aHolder) {
        this.aHolder = aHolder;
    }
    

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Acount)) {
            return false;
        }
        Acount other = (Acount) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "za.ac.tut.entities.Acount[ id=" + id + " ]";
    }
    
}
