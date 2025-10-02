public class InStorePayment extends Payment {
    public InStorePayment(PaymentProcessor processor) {
        super(processor);
    }

    @Override
    public void pay(double amount) {
        System.out.println("Starting In-Store Payment...");
        processor.process(amount);
    }
}
