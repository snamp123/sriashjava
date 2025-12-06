package org.example.spring.apigateway.practise;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.groupingBy;

public class Demo {

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 1, 2};
       Map<Integer,Long> repnum =  Arrays.stream(a).boxed().collect(groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(repnum);
    }
}
