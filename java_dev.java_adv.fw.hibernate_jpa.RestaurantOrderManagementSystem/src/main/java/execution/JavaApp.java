package execution;

import java.time.LocalDate;
import java.util.*;

import jakarta.persistence.*;
import entity.Order;
import entity.Dish;

public class JavaApp {

    public static void execution() {

        Scanner sc = new Scanner(System.in);

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("restaurant-unit");
        EntityManager em = emf.createEntityManager();

        try {
            // ----------------------------
            // 1️⃣ Add Order with Dish
            // Input: customerName orderDate dishName quantity price
            // ----------------------------
            String customerName = sc.next();
            String orderDateStr = sc.next();
            String dishName = sc.next();
            int quantity = sc.nextInt();
            double price = sc.nextDouble();

            LocalDate orderDate = LocalDate.parse(orderDateStr);

            em.getTransaction().begin();

            Order order = new Order();
            order.setCustomerName(customerName);
            order.setOrderDate(orderDate);

            Dish dish = new Dish();
            dish.setDishName(dishName);
            dish.setQuantity(quantity);
            dish.setPrice(price);
            dish.setOrder(order);

            List<Dish> dishList = new ArrayList<>();
            dishList.add(dish);
            order.setDishes(dishList);

            em.persist(order);

            em.getTransaction().commit();

            System.out.println("Order added successfully");
            System.out.println("ID: " + order.getId());
            System.out.println("Customer: " + order.getCustomerName());
            System.out.println("Order Date: " + order.getOrderDate());
            System.out.println("Dishes:");
            for (Dish d : order.getDishes()) {
                System.out.println("  Dish Name: " + d.getDishName());
                System.out.println("  Quantity: " + d.getQuantity());
                System.out.println("  Price: " + d.getPrice());
            }

            // ----------------------------
            // 2️⃣ Search Order by ID
            // Input: id
            // ----------------------------
            int searchId = sc.nextInt();
            Order orderFound = em.find(Order.class, searchId);

            if (orderFound != null) {
                System.out.println("ID: " + orderFound.getId());
                System.out.println("Customer: " + orderFound.getCustomerName());
                System.out.println("Order Date: " + orderFound.getOrderDate());
                System.out.println("Dishes:");
                for (Dish d : orderFound.getDishes()) {
                    System.out.println("  Dish Name: " + d.getDishName());
                    System.out.println("  Quantity: " + d.getQuantity());
                    System.out.println("  Price: " + d.getPrice());
                }
            } else {
                System.out.println("Order not found");
            }

            // ----------------------------
            // 3️⃣ Update Dish Quantity
            // Input: orderId dishId newQuantity
            // ----------------------------
            int orderId = sc.nextInt();
            int dishId = sc.nextInt();
            int newQuantity = sc.nextInt();

            em.getTransaction().begin();

            Dish dishFound = em.find(Dish.class, dishId);
            if (dishFound != null) {
                dishFound.setQuantity(newQuantity);
                em.merge(dishFound);
                System.out.println("Dish updated successfully");
            } else {
                System.out.println("Dish not found");
            }

            em.getTransaction().commit();

            // ----------------------------
            // 4️⃣ Delete Order
            // Input: id
            // ----------------------------
            int deleteId = sc.nextInt();

            em.getTransaction().begin();

            Order deleteOrder = em.find(Order.class, deleteId);
            if (deleteOrder != null) {
                em.remove(deleteOrder);
                System.out.println("Order deleted successfully");
            } else {
                System.out.println("Order not found");
            }

            em.getTransaction().commit();

        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}