package com.klu.fsad.exam;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClientDemo {

public static void main(String[] args)
{

ApplicationContext context =
new ClassPathXmlApplicationContext("applicationContext.xml");

LibraryDAO dao = (LibraryDAO) context.getBean("dao");

Library l = new Library("Java Book","Programming Guide","Available");

dao.insert(l);

System.out.println("Record Inserted");

dao.delete(1);

System.out.println("Record Deleted");

}

}