 public class vector {
    private String[] data;
    private int size;

    public vector() {
        data = new String[10];
        size = 0;
    }

    public void addElementFromEnd(String element) {
        if (size == data.length) {
            grow();
        }

        data[size] = element;
        size++;
    }

    public void addElementToIndex(int index, String element) {
        if (index < 0 || index > size) {
            System.out.println("невірний індекс");
            return;
        }

        if (size == data.length) {
            grow();
        }

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }

        data[index] = element;
        size++;
    }

    public void deleteElementToIndex(int index) {
        if (index < 0 || index >= size) {
            System.out.println("невірний індекс");
            return;
        }

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }

        size--;
        data[size] = null;
    }

    public String getElement(int index) {
        if (index < 0 || index >= size) {
            return "невірний індекс";
        }
        return data[index];
    }

    public int getElements() {
        return size;
    }

    public int getElementsBuffer() {
        return data.length;
    }

    private void grow() {
        String[] newData = new String[data.length * 2];

        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }

        data = newData;
    }
}
