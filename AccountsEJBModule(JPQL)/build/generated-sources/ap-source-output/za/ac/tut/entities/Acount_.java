package za.ac.tut.entities;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import za.ac.tut.entities.AccountHolder;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2026-04-20T21:30:23")
@StaticMetamodel(Acount.class)
public class Acount_ { 

    public static volatile SingularAttribute<Acount, Double> balance;
    public static volatile SingularAttribute<Acount, AccountHolder> aHolder;
    public static volatile SingularAttribute<Acount, Long> id;
    public static volatile SingularAttribute<Acount, String> type;
    public static volatile SingularAttribute<Acount, Date> creationDate;

}