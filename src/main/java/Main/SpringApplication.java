package Main;

import Model.Customer;
import Model.TableEntity;
import Model.Reservation;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;

public class SpringApplication {
    public static void main(String[] args) {
        // Create Hibernate SessionFactory using hibernate.cfg.xml
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Customer.class)
                .addAnnotatedClass(TableEntity.class)
                .addAnnotatedClass(Reservation.class)
                .buildSessionFactory();

        Session session = factory.openSession();


        try {
            // Start transaction
            session.beginTransaction();

            //  Create a customer
            Customer customer = new Customer();
            customer.setName("Aden Joe");
            customer.setPhone("1111111111");
            customer.setEmail("aden@example.com");

            //  Create a table
            TableEntity table = new TableEntity();
            table.setCapacity(4);
            table.setLocation("Indoor");

            // Create a reservation
            Reservation reservation = new Reservation();
            reservation.setDate(LocalDate.now());
            reservation.setTime(LocalTime.of(19, 30));
            reservation.setCustomer(customer);
            reservation.setTable(table);

            // Save objects
            session.save(customer);
            session.save(table);
            session.save(reservation);

            // Commit transaction
            session.getTransaction().commit();
            System.out.println("Reservation saved successfully!");

        } finally {
            session.close();
            factory.close();
        }
    }
}
