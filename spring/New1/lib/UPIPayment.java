package lib;

/**
 * UPIPayment
 */
public class UPIPayment implements Payment {
    @Override
    public void pay(){
        System.out.println("Payment made using UPI");
    }
}