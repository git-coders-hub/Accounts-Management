package za.ac.tut.entities;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2026-04-20T21:30:21")
@StaticMetamodel(AccountHolder.class)
public class AccountHolder_ { 

    public static volatile SingularAttribute<AccountHolder, String> surname;
    public static volatile SingularAttribute<AccountHolder, String> name;
    public static volatile SingularAttribute<AccountHolder, Long> id;
    public static volatile ListAttribute<AccountHolder, String> contacts;

}