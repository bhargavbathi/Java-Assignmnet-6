class Messages {

    Messages(String msg) {
        System.out.println("Constructor called with: " + msg);
    }
}

public class ArrayOfObjects {

    public static void main(String[] args) {

        Messages[] arr = new Messages[5];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = new Messages("Object " + i);
        }
    }
}