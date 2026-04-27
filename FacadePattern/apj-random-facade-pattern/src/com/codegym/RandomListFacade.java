package com.codegym;

public class RandomListFacade {
    private RandomList randomList;
    private ListFilter listFilter;
    private ListPrinter listPrinter;

    public RandomListFacade(){
        this.randomList = new RandomList();
        this.listFilter = new ListFilter();
        this.listPrinter = new ListPrinter()    ;
    }

    public void printRandomEvenList(int size, int min, int max){

        listPrinter.printList( listFilter.filterOdd(randomList.generateList(size, min, max)));
    }
}
