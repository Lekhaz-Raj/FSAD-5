package com.klu.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class LibraryDAO {

private SessionFactory factory;

public void setFactory(SessionFactory factory)
{
    this.factory = factory;
}

public void insert(Library l)
{
Session session = factory.openSession();
session.beginTransaction();

session.save(l);

session.getTransaction().commit();
session.close();
}

public void delete(int id)
{
Session session = factory.openSession();
session.beginTransaction();

Library l = session.get(Library.class,id);

if(l != null)
{
    session.delete(l);
    System.out.println("Record Deleted");
}
else
{
    System.out.println("Record Not Found");
}

session.getTransaction().commit();
session.close();
}

}