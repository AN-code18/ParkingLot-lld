package payment;

public class CreditCardPayment implements PaymentStrategy{
    @Override
    public void processPayment(double amount){
        System.out.println("Processing credit Card payment of $" + amount);
    }
}