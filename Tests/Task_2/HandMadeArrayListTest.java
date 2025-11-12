package Task_2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HandMadeArrayListTest {

    private static HandMadeArrayList<Integer> testList;

    @BeforeEach
    public void initializeTestList() {
        testList = new HandMadeArrayList<>();
    }

    @Test
    public void testAddAndGet() {
        testList.add(3);
        testList.add(7);

        assertEquals(3, testList.get(0));
        assertEquals(7, testList.get(1));
    }

    @Test
    public void createMass0LengthReturn10Size() {
        assertEquals(0, testList.getSize());
        assertEquals(10, testList.getCapacity());
    }

    @Test
    public void createMass5LengthReturn10Size() {
        for(int i = 0; i < 5; i += 1)
            testList.add(i);

        assertEquals(5, testList.getSize());
        assertEquals(10, testList.getCapacity());
    }

    @Test
    public void createMass9LengthReturn10Size() {
        for(int i = 0; i < 9; i += 1)
            testList.add(i);

        assertEquals(9, testList.getSize());
        assertEquals(10, testList.getCapacity());
    }

    @Test
    public void createMass11LengthReturn15Size() {
        for(int i = 0; i < 11; i += 1)
            testList.add(i);

        assertEquals(11, testList.getSize());
        assertEquals(15, testList.getCapacity());
    }

    //15 + 15/2(7) = 22
    @Test
    public void createMass16LengthReturn22Size() {
        for(int i = 0; i < 16; i += 1)
            testList.add(i);

        assertEquals(16, testList.getSize());
        assertEquals(22, testList.getCapacity());
    }
}