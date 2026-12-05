package src.list;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

public class MyListTest {
    private MyList myList;

    @BeforeEach
    public void init() {
        myList = new MyList<String>();
    }


    @Test
    public void iteratorTest() {
        Iterator iterator1 = myList.iterator();
        Assertions.assertFalse(iterator1.hasNext());

        String value = "value";
        for (int i = 0; i <= 4; i++) {
            myList.addFirst(value + i);
        }

        Iterator iterator2 = myList.iterator();

        for (int i = 4; i >= 0; i--) {
            Assertions.assertTrue(iterator2.hasNext());
            Assertions.assertEquals(value + i, iterator2.next());
        }

        Assertions.assertFalse(iterator2.hasNext());
    }

    @Test
    public void addFirstTest() {
        Assertions.assertEquals(0, myList.size());

        String value = "value";
        myList.addFirst(value);

        Assertions.assertEquals(1, myList.size());
    }
    
    @Test
    public void getOutOfBoundsTest() {
        Assertions.assertEquals(0, myList.size());
        
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.get(0));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.get(-1));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.get(1));

        Assertions.assertEquals(0, myList.size());
    }

    @Test
    public void getByIndexTest() {
        Assertions.assertEquals(0, myList.size());
        
        String value = "value";
        myList.addFirst(value + "0");
        myList.addFirst(value + "1");
        myList.addFirst(value + "2");
        
        Assertions.assertEquals(value + "0", myList.get(2));
        Assertions.assertEquals(value + "1", myList.get(1));
        Assertions.assertEquals(value + "2", myList.get(0));

        Assertions.assertEquals(3, myList.size());
    }

    @Test
    public void setOutOfBoundsTest() {
        Assertions.assertEquals(0, myList.size());
        
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.set(0, "0"));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.set(-1, "-1"));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.set(1, "1"));

        Assertions.assertEquals(0, myList.size());
    }

    @Test
    public void setByIndexTest() {
        Assertions.assertEquals(0, myList.size());
        
        String value = "value";
        myList.addFirst(value + "0");
        myList.addFirst(value + "1");
        myList.addFirst(value + "2");

        Assertions.assertEquals(value + "0", myList.set(2, "0 UPDATE"));
        Assertions.assertEquals(3, myList.size());
        Assertions.assertEquals("0 UPDATE", myList.get(2));

        Assertions.assertEquals(value + "1", myList.set(1, "1 UPDATE"));
        Assertions.assertEquals(3, myList.size());
        Assertions.assertEquals("1 UPDATE", myList.get(1));

        Assertions.assertEquals(value + "2", myList.set(0, "2 UPDATE"));
        Assertions.assertEquals(3, myList.size());
        Assertions.assertEquals("2 UPDATE", myList.get(0));
    }

    @Test
    public void addOutOfBoundsTest() {
        Assertions.assertEquals(0, myList.size());

        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.add(-1, "-1"));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.add(1, "1"));

        Assertions.assertEquals(0, myList.size());
    }

    @Test
    public void addToEndTest() {
        Assertions.assertEquals(0, myList.size());

        String value = "value";
        myList.add(0, value + "0");

        Assertions.assertEquals(1, myList.size());

        myList.add(1, value + "1");
        myList.add(2, value + "2");
        myList.add(3, value + "3");
        myList.add(4, value + "4");
        myList.add(5, value + "5");

        Assertions.assertEquals(6, myList.size());

        for (int i = 0; i < myList.size(); i++) {
            Assertions.assertEquals(value + i, myList.get(i));
        }
    }

    @Test
    public void addInMiddleTest() {
        Assertions.assertEquals(0, myList.size());

        String value = "value";
        myList.add(0, value + "0");
        myList.add(1, value + "1");
        myList.add(2, value + "2");
        myList.add(3, value + "3");
        myList.add(4, value + "4");
        myList.add(5, value + "5");

        myList.add(3, value + "3" + " new");

        Assertions.assertEquals(7, myList.size());


        for (int i = 0; i < myList.size(); i++) {
            if (i < 3) {
                Assertions.assertEquals(value + i, myList.get(i));
            }

            else if (i == 3) {
                Assertions.assertEquals(value + "3" + " new", myList.get(i));
            }

            else {
                Assertions.assertEquals(value + (i - 1), myList.get(i));
            }

        }
    }

    @Test
    public void removeEmptyTest() {
        Assertions.assertEquals(0, myList.size());

        String value = "value";

        Assertions.assertFalse(myList.remove(value));

        Assertions.assertEquals(0, myList.size());
    }

    @Test
    public void removeContainedTest() {
        Assertions.assertEquals(0, myList.size());

        String value = "value";
        myList.addFirst(value);

        Assertions.assertTrue(myList.remove(value));
        Assertions.assertFalse(myList.remove(value));

        Assertions.assertEquals(0, myList.size());
    }

    @Test
    public void removeNotContainedTest() {
        Assertions.assertEquals(0, myList.size());

        String value = "value";
        myList.addFirst(value);

        Assertions.assertFalse(myList.remove(value + "NOT"));

        Assertions.assertEquals(1, myList.size());
    }

    @Test
    public void removeOutOfBoundsTest() {
        Assertions.assertEquals(0, myList.size());

        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.remove(0));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.remove(-1));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> myList.remove(1));

        Assertions.assertEquals(0, myList.size());
    }

    @Test
    public void removeFirstTest() {
        Assertions.assertEquals(0, myList.size());

        myList.addFirst("0");
        myList.addFirst("1");
        myList.addFirst("2");

        Assertions.assertEquals(3, myList.size());

        Assertions.assertEquals("2", myList.remove(0));

        Assertions.assertEquals(2, myList.size());

        Assertions.assertEquals("1", myList.get(0));
        Assertions.assertEquals("0", myList.get(1));

    }

    @Test
    public void removeMiddleTest() {
        Assertions.assertEquals(0, myList.size());

        myList.addFirst("0");
        myList.addFirst("1");
        myList.addFirst("2");
        myList.addFirst("3");

        Assertions.assertEquals(4, myList.size());

        Assertions.assertEquals("2", myList.remove(1));

        Assertions.assertEquals(3, myList.size());

        Assertions.assertEquals("3", myList.get(0));
        Assertions.assertEquals("1", myList.get(1));
        Assertions.assertEquals("0", myList.get(2));
    }

    @Test
    public void removeLastTest() {
        Assertions.assertEquals(0, myList.size());

        myList.addFirst("0");
        myList.addFirst("1");
        myList.addFirst("2");
        myList.addFirst("3");

        Assertions.assertEquals(4, myList.size());

        Assertions.assertEquals("0", myList.remove(3));

        Assertions.assertEquals(3, myList.size());

        Assertions.assertEquals("3", myList.get(0));
        Assertions.assertEquals("2", myList.get(1));
        Assertions.assertEquals("1", myList.get(2));
    }

    @Test
    public void containedTest() {
        String value = "value";
        myList.addFirst(value);

        Assertions.assertTrue(myList.contains(value));
    }

    @Test
    public void notContainedTest() {
        String value = "value";
        myList.addFirst(value);

        Assertions.assertFalse(myList.contains(value + "NOT"));
    }

}
