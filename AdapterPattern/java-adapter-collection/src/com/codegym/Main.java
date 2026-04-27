package com.codegym;

import java.util.HashSet;

import java.util.Set;

public class Main {

    public static void main(String[] args) {
        Set<Integer> mySet = new HashSet<>();
        mySet.add(5);
        mySet.add(2);
        mySet.add(1);
        CollectionUtilsAdapter adapter = new CollectionUtilsAdapter();

       int result = adapter.findMax(myset);

        }
    }
}
