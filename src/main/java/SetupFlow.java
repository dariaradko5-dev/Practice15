public class SetupFlow {
    @Step(order = 1)
    private void init() {
        System.out.println("init method");
    }
    @Step(order = 2)
    private void run() {
        System.out.println("run method");
    }
    @Step(order = 3)
    private void exit() {
        System.out.println("exit method");
    }
}
