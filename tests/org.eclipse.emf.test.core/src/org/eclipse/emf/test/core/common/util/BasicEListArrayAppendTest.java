// SPDX-License-Identifier: EPL-2.0
package org.eclipse.emf.test.core.common.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.eclipse.emf.common.util.BasicEList;
import org.junit.Test;

public class BasicEListArrayAppendTest
{
  @Test
  public void appendSliceWithSpareCapacity()
  {
    final List<Integer> additions = new ArrayList<Integer>();
    BasicEList<String> list = new BasicEList<String>(8)
    {
      private static final long serialVersionUID = 1L;

      @Override
      protected void didAdd(int index, String value)
      {
        additions.add(index);
      }
    };

    list.add("prefix");
    Object[] values = { "skip", "A", "B", "skip" };
    assertTrue(list.addAllUnique(values, 1, 3));
    assertEquals(Arrays.asList("prefix", "A", "B"), list);
    assertFalse(list.addAllUnique(values, 2, 2));
    assertEquals(3, list.size());
    assertEquals(Arrays.asList(0, 1, 2), additions);
  }

  @Test
  public void appendAtExactCapacity()
  {
    BasicEList<String> list = new BasicEList<String>(2);
    list.add("A");
    assertTrue(list.addAllUnique(new String[] { "B" }, 0, 1));
    assertEquals(Arrays.asList("A", "B"), list);
  }

  @Test
  public void appendMatchesInsertionAtEnd()
  {
    String[] values = { "A", "B", "C", "D" };
    for (int capacity = 0; capacity <= 8; ++capacity)
    {
      for (int start = 0; start <= values.length; ++start)
      {
        for (int end = start; end <= values.length; ++end)
        {
          BasicEList<String> appended = new BasicEList<String>(capacity);
          BasicEList<String> inserted = new BasicEList<String>(capacity);
          assertEquals(inserted.addAllUnique(inserted.size(), values, start, end), appended.addAllUnique(values, start, end));
          assertEquals(inserted, appended);
        }
      }
    }
  }
}
