package dev.breno.labs.week06;

import java.util.List;
import java.util.NoSuchElementException;

public class GenericUtils {

    public static  <T extends Comparable<T>> T max(List<T> elements) {
        if(elements.isEmpty()){
            throw new NoSuchElementException();
        }
        T biggest = elements.get(0);


        for (T element : elements) {

            if (element.compareTo(biggest) > 0) {
                biggest = element;
            }

        }

        return biggest;
    }


    public static <E> void copy(List<? extends E> source, List<? super E> destination) {
        for(E element: source){
            destination.add(element);
        }

    }
}
