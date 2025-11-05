package com.mypackage;


import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 : addEmployee(sc);
                break;
                case 2 : viewEmployees();
                break;
                case 3: updateEmployee(sc);
                break;
                case 4 : deleteEmployee(sc);
                break;
                case 5 : {
                    HibernateUtil.shutdown();
                    System.out.println("Exiting...");
                    return;
                  
                }
                 default: System.out.println("Invalid choice!");
                break;
            }
        }
    }

    private static void addEmployee(Scanner sc) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter department: ");
        String dept = sc.nextLine();
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        Employee e = new Employee(name, age, dept, salary);
        session.persist(e);

        tx.commit();
        session.close();
        System.out.println("Employee added successfully!");
    }

    private static void viewEmployees() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employee> employees = session.createQuery("from Employee", Employee.class).list();
        System.out.println("\n--- Employee List ---");
        employees.forEach(System.out::println);
        session.close();
    }

    private static void updateEmployee(Scanner sc) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter employee ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Employee e = session.get(Employee.class, id);
        if (e != null) {
            System.out.print("New name (" + e.getName() + "): ");
            String name = sc.nextLine();
            if (!name.isEmpty()) e.setName(name);

            System.out.print("New age (" + e.getAge() + "): ");
            String ageStr = sc.nextLine();
            if (!ageStr.isEmpty()) e.setAge(Integer.parseInt(ageStr));

            System.out.print("New department (" + e.getDepartment() + "): ");
            String dept = sc.nextLine();
            if (!dept.isEmpty()) e.setDepartment(dept);

            System.out.print("New salary (" + e.getSalary() + "): ");
            String salStr = sc.nextLine();
            if (!salStr.isEmpty()) e.setSalary(Double.parseDouble(salStr));

            session.merge(e);
            tx.commit();
            System.out.println("Employee updated!");
        } else {
            System.out.println("Employee not found!");
        }
        session.close();
    }

    private static void deleteEmployee(Scanner sc) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter employee ID to delete: ");
        int id = sc.nextInt();
        Employee e = session.get(Employee.class, id);

        if (e != null) {
            session.remove(e);
            tx.commit();
            System.out.println("Employee deleted!");
        } else {
            System.out.println("Employee not found!");
        }
        session.close();
    }
}




         
      
         
         
         
        
    