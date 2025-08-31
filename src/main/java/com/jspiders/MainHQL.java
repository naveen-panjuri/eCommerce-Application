package com.jspiders;

import com.jspiders.data.util.HibernateUtils;
import com.jspiders.services.ProductService;

/**
 * Hibernate Query Language
 What is HQL?
 •	HQL stands for Hibernate Query Language.
 •	It is object-oriented and similar to SQL but works with Java classes and objects instead of
     database tables and columns.
 •	Example: Instead of writing SELECT * FROM contact, you write:


 Key Features of HQL
 1.	Object-Oriented – Uses class names & property names, not table/column names.
 2.	Portable – Works across databases (SQL dialect handled by Hibernate).
 3.	Supports Relationships – Can navigate associations (@OneToOne, @OneToMany, etc.).
 4.	Powerful – Supports joins, group by, aggregate functions, etc.


 Basic Select
 Query query = session.createQuery("FROM EntityClassName");
 List<EntityClassName> data = query.list();

 Selecting Specific Fields
 Query query = session.createQuery("SELECT c.name, c.email FROM EntityClassName c");
 List<Object[]> results = query.list();

 Where Clause
 Query query = session.createQuery("FROM EntityClassName c WHERE c.name = :name");
 query.setParameter("name", "value");
 List<EntityClassName> results = query.list();

 Joins

 a) Inner Join
 Query query = session.createQuery("SELECT c.memberName, p.memberName FROM
 EntityClassName1 c INNER JOIN c.EntityClassName2 p");
 List<Object[]> results = query.list();

 b) Left Join
 Query query = session.createQuery(
 "SELECT c.memberName, cl.memberName FROM EntityClassName1 c LEFT JOIN c.EntityClassName2 cl"
 );

 Order By
 Query query = session.createQuery("FROM EntityClassName c ORDER BY c.name ASC");

 Aggregate Functions
 Query query = session.createQuery("SELECT COUNT(c) FROM EntityClassName c");
 Long count = (Long) query.uniqueResult();

 Update
 Query query = session.createQuery("UPDATE EntityClassName c SET c.memberName = :memberName WHERE c.id = :id");
 query.setParameter("memberName", "value");
 query.setParameter("id", 5);
 int rows = query.executeUpdate();

 Delete
 Query query = session.createQuery("DELETE FROM EntityClassName c WHERE c.id = :id");
 query.setParameter("id", 10);
 int rows = query.executeUpdate();
 */

public class MainHQL {
    public static void main(String[] args) {
        ProductService productService=new ProductService();
//      productService.findProductByName("iphone");
//      productService.findProductByPrice(10000);
        //productService.updateProductPrice(150000,1);  //not working
        productService.findByName("samsung");

    }

}
