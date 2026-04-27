package com.codegym;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import com.codegym.CollectionUtils;

public class CollectionUtilsAdapter implements CollectionUtils{
  @Override
  public int findMax(Set<Integer> numbers){
      List<Integer> list = new ArrayList<>(numbers);
      CollectionUtils collectionUtils = new CollectionUtils();
      int max = collectionUtils.findMax(list);
      return max;
  }



}
