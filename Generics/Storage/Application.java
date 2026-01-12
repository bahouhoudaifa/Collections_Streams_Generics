public class Application {
    public static void main(String[] args) {
        System.out.println("Testing GenericStorage<Integer>");
        GenericStorage<Integer> intStorage = new GenericStorage<>();

        intStorage.addElement(10);
        intStorage.addElement(20);
        intStorage.addElement(30);
        System.out.println("Added 10, 20, 30.");

        System.out.println("Current size: " + intStorage.getSize());

        System.out.println("Element at index 1: " + intStorage.getElement(1));

        intStorage.removeElement(1);
        System.out.println("Removed element at index 1.");

        System.out.println("New size: " + intStorage.getSize());
        System.out.println("Element at index 1 is now: " + intStorage.getElement(1));

        System.out.println("------------------------------------------------------");


        System.out.println("Testing GenericStorage<String>");
        GenericStorage<String> strStorage = new GenericStorage<>();

        strStorage.addElement("Java");
        strStorage.addElement("Generics");
        strStorage.addElement("Collections");
        System.out.println("Added 'Java', 'Generics', 'Collections'.");

        String retrievedStr = strStorage.getElement(0);
        System.out.println("Element at index 0: " + retrievedStr);

        strStorage.removeElement(0);
        System.out.println("Removed element at index 0.");

        System.out.println("Current size: " + strStorage.getSize());
        System.out.println("Element at index 0 is now: " + strStorage.getElement(0));


        System.out.println("------------------------------------------------------");

        System.out.println("Testing GenericStorage<Double>");
        GenericStorage<Double> doubleStorage = new GenericStorage<>();

        doubleStorage.addElement(5.5);
        doubleStorage.addElement(10.1);
        System.out.println("Added 5.5, 10.1.");

        System.out.println("Current size: " + doubleStorage.getSize());

        System.out.println("Element at index 1: " + doubleStorage.getElement(1));

        doubleStorage.removeElement(1);
        System.out.println("Removed element at index 1.");

        System.out.println("Final size: " + doubleStorage.getSize());
    }
}