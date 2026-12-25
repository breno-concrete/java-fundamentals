package dev.breno.labs.week07;

import java.util.List;
import java.util.Set;

public class ErasureLab {


    public static boolean isList(Object someObject) {
        return someObject instanceof List<?>;
    }

    public static String kind(List<String> stringList) {
        return "list";
    }

    public static String kind(Set<String> stringSet) {
        return "set";
    }
}
