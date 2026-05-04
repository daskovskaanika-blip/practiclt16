 public class Main {
    public static void main(String[] args) {

        vector myVec = new vector();

        myVec.addElementFromEnd("пєпє");
        myVec.addElementFromEnd("мємє");

        System.out.println("елементів: " + myVec.getElements());
        System.out.println("в буфері: " + myVec.getElementsBuffer());
        myVec.addElementToIndex(1, "новий");
        System.out.println("елемент [1]: " + myVec.getElement(1));
        myVec.deleteElementToIndex(0);
        System.out.println("\nпісля видалення:");
        for (int i = 0; i < myVec.getElements(); i++) {
            System.out.println(myVec.getElement(i));
        }
    }
}