package dev.breno.labs.week07;

import java.util.List;

public record Person(String name, List<String> nicknameList) {
    public Person {
        nicknameList = List.copyOf(nicknameList);
    }
}
