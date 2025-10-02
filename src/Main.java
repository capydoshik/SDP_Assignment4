public class Main {
    public static void main(String[] args) {
        Payment onlinePayment = new OnlinePayment(new CreditCardProcessor());
        onlinePayment.pay(120.50);

        Payment inStorePayment = new InStorePayment(new PayPalProcessor());
        inStorePayment.pay(80.00);
    }
}
