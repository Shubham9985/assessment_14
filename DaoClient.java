package com.abes.client;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.abes.dao.*;
import com.abes.entity.*;

public class DaoClient {

    static OrderDao dao = new OrderDaoImpl();
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        String opt = null;

        do {

            System.out.println("1-ADD, 2--VIEW BY ORDER ID, 3--VIEW BY CUSTOMER NAME");

            int mtype = scan.nextInt();

            processMenu(mtype);

            System.out.println("press y to continue");

            opt = scan.next();

        } while(opt.equalsIgnoreCase("y"));

    }

    public static void processMenu(int mtype) {

        switch(mtype) {

        case 1:
            addOrder();
            break;

        case 2:
            viewOrderByOrderID();
            break;

        case 3:
            viewOrdersByCustName();
            break;

        default:
            System.out.println("Invalid option");
        }
    }

    public static void addOrder() {

        System.out.println("Enter Order Date (yyyy-mm-dd):");
        LocalDate date = LocalDate.parse(scan.next());

        System.out.println("Enter Order Amount:");
        double amt = scan.nextDouble();

        System.out.println("Enter Customer ID:");
        int cid = scan.nextInt();

        Customer c = new Customer(cid);

        Order order = new Order();
        order.setOrder_date(date);
        order.setOrder_amt(amt);
        order.setCustomer(c);

        dao.addOrder(order);
    }

    public static void viewOrderByOrderID() {

        System.out.println("Enter Order ID:");
        int id = scan.nextInt();

        Order order = dao.viewOrderById(id);

        if(order != null) {
            System.out.println("Order ID: " + order.getOrder_id());
            System.out.println("Order Amount: " + order.getOrder_amt());
            System.out.println("Order Date: " + order.getOrder_date());
            System.out.println("Customer ID: " + order.getCustomer().getCustomer_id());
        }
        else {
            System.out.println("Order Not Found");
        }
    }

    public static void viewOrdersByCustName() {

        System.out.println("Enter Customer Name:");
        String name = scan.next();

        List<Order> list = dao.viewOrdersByCustomerName(name);

        for(Order o : list) {

            System.out.println("Order ID: " + o.getOrder_id());
            System.out.println("Amount: " + o.getOrder_amt());
            System.out.println("Date: " + o.getOrder_date());
            System.out.println("-------------------");
        }
    }
}