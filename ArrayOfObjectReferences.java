class Message {

    Message(String msg) {
        System.out.println("Constructor called with: " + msg);
    }
}

public class ArrayOfObjectReferences {

    public static void main(String[] args) {

        Message[] arr = new Message[5]; // only references created

        System.out.println("Array created");

    }
}