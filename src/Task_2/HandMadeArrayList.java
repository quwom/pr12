package Task_2;

public class HandMadeArrayList<T> {

    private int size = 0;
    private int capacity = 10;
    private Object[] elements;

    public HandMadeArrayList() {
        this.elements = new Object[capacity];
    }

    //Аналогия ArrayList там тоже можно заранее указать размер списка
    public HandMadeArrayList(int startSize) {
        this.capacity = startSize;
        //this(); Нужно вызывать конструктор в начале конструктора,
        // а это не логично для моей ситуации, поэтому придётся дублировать код
        this.elements = new Object[capacity];
    }

    /**
     * Сначала проверяем, достиг ли размер массива вместимости.
     * Если достиг — увеличиваем вместимость, иначе сразу добавляем элемент
     */
    public void add(T newElement) {
        // Допишите проверку
        if (size == capacity) {
            grow();
        }

        elements[size] = newElement;
        size += 1;
        /* Допишите код, который добавит очередной элемент в массив
           и увеличит размер массива на единицу.*/
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException("Element with index " + index + " does not exist");
        }
        return (T) this.elements[index];
    }

    /**
     * Заменяем текущий массив элементов elements на новый с вместимостью +50%
     */
    private void grow() {
        // Новый массив
        capacity = capacity + capacity / 2;
        Object[] newArray = new Object[capacity];
        // Допишите цикл, который копирует все элементы из массива elements в новый массив newArray
        // Копируем элементы из старого массива в новый

        for(int i = 0; i < size; i += 1)
            newArray[i] = elements[i];

        // Возвращаемый новый массив
        this.elements = newArray;
    }

    //Хочу написать чисто тесты, не ручную проверку, практика тестов штука полезная
    // org.junit.jupiter надо запомнить)
    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    /*public static void main(String[] args) {
        final var ar = new HandMadeArrayList<Integer>();
        for (int i = 0; i < 2000; i++) {
            ar.add(i);
        }
        System.out.println(ar.size);
    }*/
}
