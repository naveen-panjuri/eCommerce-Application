package com.jspiders.services;

import com.jspiders.data.entities.ProductEntity;
import com.jspiders.data.util.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ProductService {

    //named queries.....
    public void findByName(String name){
        Session session= HibernateUtils.getSession();
        Transaction tx=session.beginTransaction();

        Query<ProductEntity> query = session.createNamedQuery("findProductByName", ProductEntity.class);
        query.setParameter("name",name);

        List<ProductEntity> result = query.getResultList();
        result.forEach((product)->{
            System.out.println(product);
        });
        tx.commit();
        HibernateUtils.shutdown();

    }



    // select statements with where-clause


    public void findProductByName(String name){
        Session session= HibernateUtils.getSession();
        Transaction tx=session.beginTransaction();

        String findProductByNameHQL="FROM ProductEntity p where p.name= :name";
        Query<ProductEntity> query = session.createQuery(findProductByNameHQL, ProductEntity.class);
        query.setParameter("name",name);
        List<ProductEntity> result = query.getResultList();
        result.forEach((product)->{
            System.out.println(product);
        });
        tx.commit();
        HibernateUtils.shutdown();

    }

    // select statements with where-clause

    public void findProductByPrice(double price){
        Session session= HibernateUtils.getSession();
        Transaction tx=session.beginTransaction();

        String findProductByPriceHQL="FROM ProductEntity p where p.price> :price";
        Query<ProductEntity> query = session.createQuery(findProductByPriceHQL, ProductEntity.class);
        query.setParameter("price",price);
        List<ProductEntity> result = query.getResultList();
        result.forEach((product)->{
            System.out.println(product);
        });
        tx.commit();
        HibernateUtils.shutdown();

    }

    // Queries on update
    public void updateProductPrice(double price,int id){
        Session session= HibernateUtils.getSession();
        Transaction tx=session.beginTransaction();
        String updateProductHQL="UPDATE ProductEntity p set p.price = :price where p.id=:id";
        Query<ProductEntity> query = session.createQuery(updateProductHQL, ProductEntity.class);
        query.setParameter("price",price);
        query.setParameter("id",id);
        int rows= query.executeUpdate();
        System.out.println(rows);
        tx.commit();
        HibernateUtils.shutdown();

    }

}
