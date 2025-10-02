public class OnlinePayment extends Payment {
    public OnlinePayment(PaymentProcessor processor) {
        super(processor);
    }

    @Override
    public void pay(double amount) {
        System.out.println("Starting Online Payment...");
        processor.process(amount);
    }
}
