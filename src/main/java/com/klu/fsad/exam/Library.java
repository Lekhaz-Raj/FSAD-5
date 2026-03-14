package com.klu.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name="library")

public class Library {

@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private int id;

private String name;
private String description;
private String status;

public Library(){}

public Library(String name,String description,String status)
{
this.name=name;
this.description=description;
this.status=status;
}

public int getId(){return id;}

public String toString()
{
return id+" "+name+" "+description+" "+status;
}

}