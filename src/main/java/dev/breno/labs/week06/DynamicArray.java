package dev.breno.labs.week06;


public class DynamicArray<T>{
    private Object[] array;
    private int size;
    private static final int INITIAL_CAPACITY = 4;

    public DynamicArray () {
        this.array = new Object[INITIAL_CAPACITY];
    }


    public void add(T value) {
        if(size == array.length) {
            resize();
        }

        array[size] = value;
        size++;
    }

    public T get(int i){
        if(i > size - 1 || i < 0){
            throw new IndexOutOfBoundsException();
        }

        @SuppressWarnings("unchecked") // safe: add(T) is the only way in, so every slot holds a T
        T item = (T) array[i];
        return item;
    }

    public int size(){
        return size;
    }

    private void resize() {
        Object[] newArray = new Object[size * 2];
        for (int i = 0; i < size; i++) {
            newArray[i] = array[i];
        }
        array = newArray;
    }
}
