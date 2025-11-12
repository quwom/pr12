package Task_3;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HandMadeLinkedListTest {
    private HandMadeLinkedList<Integer> integers;

    @BeforeEach
    public void beforeEach() {
        integers = new HandMadeLinkedList<>();
    }

    @Test
    void CheckAddFirstAndGetFirstMethods() {
        integers.addFirst(1);
        integers.addFirst(2);
        int expectedAnswer = 2;

        assertEquals(expectedAnswer, integers.getFirst());
    }

    @Test
    void CheckAddLastAndGetLastMethods() {
        integers.addLast(3);
        integers.addLast(4);
        int expectedAnswer = 4;

        assertEquals(expectedAnswer, integers.getLast());
    }

    @Test
    void size() {
        integers.addFirst(1);
        integers.addFirst(2);
        integers.addFirst(3);
        integers.addLast(4);
        integers.addLast(5);
        integers.addFirst(1);
        int expectedAnswer = 6;

        assertEquals(expectedAnswer, integers.size());
    }
}