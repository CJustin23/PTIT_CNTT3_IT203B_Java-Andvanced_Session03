package bai1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>(
                List.of(
                        new User("Alice", "a@gmail.com", "ACTIVE"),
                        new User("Bob", "b@gmail.com", "INACTIVE"),
                        new User("Bob", "b@gmail.com", "INACTIVE")
                )
        );
        users.forEach(System.out::println);

    }
}
