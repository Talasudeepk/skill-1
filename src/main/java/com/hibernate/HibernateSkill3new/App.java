package com.hibernate.HibernateSkill3new;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class App {

	static SessionFactory factory = new Configuration()
	        .configure("/hibernate.cfg.xml")
	        .addAnnotatedClass(Product.class)
	        .buildSessionFactory();

    public static void main(String[] args) {
        insertProducts();
        sortByPriceAsc();
        sortByPriceDesc();
        sortByQuantityDesc();
        paginationFirst3();
        paginationNext3();
        countAll();
        countWithQuantity();
        countGroupedByDesc();
        minMaxPrice();
        groupByDescription();
        filterByPriceRange(100, 700);
        likeStartsWith("L");
        likeEndsWith("e");
        likeContains("on");
        exactLength(5);
        factory.close();
    }

    // TASK 2 - Insert 8 products
    static void insertProducts() {
        Session s = factory.openSession();
        Transaction t = s.beginTransaction();
        s.persist(new Product("Laptop",     "Electronics", 999.99, 10));
        s.persist(new Product("Phone",      "Electronics", 499.99, 25));
        s.persist(new Product("Keyboard",   "Accessories", 149.99, 50));
        s.persist(new Product("Monitor",    "Electronics", 299.99,  8));
        s.persist(new Product("Mouse",      "Accessories",  49.99, 75));
        s.persist(new Product("Headphones", "Accessories", 199.99, 30));
        s.persist(new Product("Tablet",     "Electronics", 649.99, 15));
        s.persist(new Product("Webcam",     "Accessories",  89.99, 40));
        t.commit();
        s.close();
        System.out.println("\n✅ TASK 2: 8 Products Inserted!");
    }

    // TASK 3a - Sort by price ASC
    static void sortByPriceAsc() {
        Session s = factory.openSession();
        List<Product> list = s.createQuery(
            "FROM Product ORDER BY price ASC", Product.class).list();
        System.out.println("\n📋 TASK 3a - Price Ascending:");
        list.forEach(System.out::println);
        s.close();
    }

    // TASK 3b - Sort by price DESC
    static void sortByPriceDesc() {
        Session s = factory.openSession();
        List<Product> list = s.createQuery(
            "FROM Product ORDER BY price DESC", Product.class).list();
        System.out.println("\n📋 TASK 3b - Price Descending:");
        list.forEach(System.out::println);
        s.close();
    }

    // TASK 4 - Sort by quantity DESC
    static void sortByQuantityDesc() {
        Session s = factory.openSession();
        List<Product> list = s.createQuery(
            "FROM Product ORDER BY quantity DESC", Product.class).list();
        System.out.println("\n📋 TASK 4 - Quantity Highest First:");
        list.forEach(System.out::println);
        s.close();
    }

    // TASK 5a - First 3 products
    static void paginationFirst3() {
        Session s = factory.openSession();
        List<Product> list = s.createQuery("FROM Product", Product.class)
            .setFirstResult(0).setMaxResults(3).list();
        System.out.println("\n📋 TASK 5a - First 3 Products:");
        list.forEach(System.out::println);
        s.close();
    }

    // TASK 5b - Next 3 products
    static void paginationNext3() {
        Session s = factory.openSession();
        List<Product> list = s.createQuery("FROM Product", Product.class)
            .setFirstResult(3).setMaxResults(3).list();
        System.out.println("\n📋 TASK 5b - Next 3 Products:");
        list.forEach(System.out::println);
        s.close();
    }

    // TASK 6a - Count all
    static void countAll() {
        Session s = factory.openSession();
        Long count = s.createQuery(
            "SELECT COUNT(p) FROM Product p", Long.class).uniqueResult();
        System.out.println("\n📋 TASK 6a - Total Products: " + count);
        s.close();
    }

    // TASK 6b - Count where quantity > 0
    static void countWithQuantity() {
        Session s = factory.openSession();
        Long count = s.createQuery(
            "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0",
            Long.class).uniqueResult();
        System.out.println("\n📋 TASK 6b - Products with quantity > 0: " + count);
        s.close();
    }

    // TASK 6c - Count grouped by description
    static void countGroupedByDesc() {
        Session s = factory.openSession();
        List<Object[]> rows = s.createQuery(
            "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
            Object[].class).list();
        System.out.println("\n📋 TASK 6c - Count by Category:");
        for (Object[] r : rows)
            System.out.println("  " + r[0] + " → " + r[1]);
        s.close();
    }

    // TASK 6d - Min and Max price
    static void minMaxPrice() {
        Session s = factory.openSession();
        Object[] r = s.createQuery(
            "SELECT MIN(p.price), MAX(p.price) FROM Product p",
            Object[].class).uniqueResult();
        System.out.println("\n📋 TASK 6d - Min Price: " + r[0] +
                           " | Max Price: " + r[1]);
        s.close();
    }

    // TASK 7 - GROUP BY
    static void groupByDescription() {
        Session s = factory.openSession();
        List<Object[]> rows = s.createQuery(
            "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
            Object[].class).list();
        System.out.println("\n📋 TASK 7 - GROUP BY Description:");
        for (Object[] r : rows)
            System.out.println("  " + r[0] + " : " + r[1] + " item(s)");
        s.close();
    }

    // TASK 8 - WHERE price range
    static void filterByPriceRange(double min, double max) {
        Session s = factory.openSession();
        List<Product> list = s.createQuery(
            "FROM Product p WHERE p.price BETWEEN :min AND :max",
            Product.class)
            .setParameter("min", min)
            .setParameter("max", max).list();
        System.out.println("\n📋 TASK 8 - Price between " + min +
                           " and " + max + ":");
        list.forEach(System.out::println);
        s.close();
    }

    // TASK 9a - LIKE starts with
    static void likeStartsWith(String ch) {
        Session s = factory.openSession();
        List<Product> list = s.createQuery(
            "FROM Product p WHERE p.name LIKE :p", Product.class)
            .setParameter("p", ch + "%").list();
        System.out.println("\n📋 TASK 9a - Names starting with '" + ch + "':");
        list.forEach(System.out::println);
        s.close();
    }

    // TASK 9b - LIKE ends with
    static void likeEndsWith(String ch) {
        Session s = factory.openSession();
        List<Product> list = s.createQuery(
            "FROM Product p WHERE p.name LIKE :p", Product.class)
            .setParameter("p", "%" + ch).list();
        System.out.println("\n📋 TASK 9b - Names ending with '" + ch + "':");
        list.forEach(System.out::println);
        s.close();
    }

    // TASK 9c - LIKE contains
    static void likeContains(String ch) {
        Session s = factory.openSession();
        List<Product> list = s.createQuery(
            "FROM Product p WHERE p.name LIKE :p", Product.class)
            .setParameter("p", "%" + ch + "%").list();
        System.out.println("\n📋 TASK 9c - Names containing '" + ch + "':");
        list.forEach(System.out::println);
        s.close();
    }

    // TASK 9d - Exact character length
    static void exactLength(int len) {
        Session s = factory.openSession();
        String pattern = "_".repeat(len);
        List<Product> list = s.createQuery(
            "FROM Product p WHERE p.name LIKE :p", Product.class)
            .setParameter("p", pattern).list();
        System.out.println("\n📋 TASK 9d - Names with exactly " +
                           len + " characters:");
        list.forEach(System.out::println);
        s.close();
    }
}


