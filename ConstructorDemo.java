class ConstructorDemo {

    ConstructorDemo() {
        this("Execution");
        System.out.println("First constructor");
    }

    ConstructorDemo(String message) {
        System.out.println("Second constructor: " + message);
    }

    public static void main(String[] args) {
        ConstructorDemo demo = new ConstructorDemo();
    }
}