public class PracticeMain {
    public static void main(String[] args) throws Exception {
        System.out.println("Task1");
        ClassInfoPrinter.print(Book.class);
        System.out.println("Task2");
        String classNameCard = "CardPaymentService";
        String classNameCash = "CashPaymentService";
        PaymentService cardPaymentService = (PaymentService) ServiceFactory.create(classNameCard);
        PaymentService cashPaymentService = (PaymentService) ServiceFactory.create(classNameCash);
        cardPaymentService.pay(100.0);
        cashPaymentService.pay(50.0);
        System.out.println("Task3");
        SetupFlow setupFlow= new SetupFlow();
        StepRunner.run(setupFlow);

    }
}
