package com.inventory.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductDAO {

public void insertProduct(Product p){

Session session = HibernateUtil.getSessionFactory().openSession();
session.beginTransaction();

session.save(p);

session.getTransaction().commit();
session.close();
}

public void sortByPrice(){

Session session = HibernateUtil.getSessionFactory().openSession();

Query<Product> q = session.createQuery("FROM Product ORDER BY price",Product.class);

List<Product> list = q.list();

for(Product p : list){
System.out.println(p.getName()+" "+p.getPrice());
}

session.close();
}

public void countProducts(){

Session session = HibernateUtil.getSessionFactory().openSession();

Query<Long> q = session.createQuery("SELECT COUNT(*) FROM Product",Long.class);

Long count = q.uniqueResult();

System.out.println("Total Products: "+count);

session.close();
}

}