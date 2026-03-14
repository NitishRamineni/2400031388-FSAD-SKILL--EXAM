import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import jakarta.persistence.*;

@Entity
@Table(name="shipment")
class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String productName;
    private String origin;
    private String destination;
    private double weight;

    public Shipment(){}

    public Shipment(String productName,String origin,String destination,double weight){
        this.productName=productName;
        this.origin=origin;
        this.destination=destination;
        this.weight=weight;
    }

    public int getId(){ return id; }

    public String getProductName(){ return productName; }
    public void setProductName(String productName){ this.productName=productName; }

    public String getOrigin(){ return origin; }
    public void setOrigin(String origin){ this.origin=origin; }

    public String getDestination(){ return destination; }
    public void setDestination(String destination){ this.destination=destination; }

    public double getWeight(){ return weight; }
    public void setWeight(double weight){ this.weight=weight; }
}

public class ShipmentHQLExample {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Shipment.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Shipment s1 = new Shipment("Laptop","Hyderabad","Delhi",5.5);
        Shipment s2 = new Shipment("Mobile","Chennai","Mumbai",2.0);

        session.save(s1);
        session.save(s2);

        tx.commit();

        session = factory.openSession();
        List<Shipment> list = session.createQuery("from Shipment",Shipment.class).list();

        System.out.println("Shipment Records:");
        for(Shipment s : list){
            System.out.println(s.getId()+" "+s.getProductName()+" "+s.getOrigin()+" "+s.getDestination()+" "+s.getWeight());
        }

        session = factory.openSession();
        tx = session.beginTransaction();

        session.createQuery(
                "update Shipment set destination='Bangalore' where id=1")
                .executeUpdate();

        tx.commit();

        session = factory.openSession();
        tx = session.beginTransaction();

        session.createQuery("delete from Shipment where id=2")
                .executeUpdate();

        tx.commit();

        System.out.println("Operations completed successfully");

        factory.close();
    }
}