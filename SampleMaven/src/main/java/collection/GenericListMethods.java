package collection;

import java.util.ArrayList;
import java.util.List;

public class GenericListMethods {

    public static void main(String[] args) {

        List<String> color = new ArrayList<>();

        // add()
        color.add("Red");
        color.add("Blue");
        color.add("Green");
        color.add("Red");

        System.out.println(color);

        // get()
        System.out.println(color.get(1));

        // indexOf()
        System.out.println(color.indexOf("Red"));

        // lastIndexOf()
        System.out.println(color.lastIndexOf("Red"));

        // contains()
        System.out.println(color.contains("Green"));

        // set()
        color.set(2, "Yellow");
        System.out.println(color);

        // remove()
        color.remove("Blue");
        System.out.println( color);

        // size()
        System.out.println(color.size());

        // isEmpty()
        System.out.println(color.isEmpty());
    }
}