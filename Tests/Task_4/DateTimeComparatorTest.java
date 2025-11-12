package Task_4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DateTimeComparatorTest {
    public DateTimeComparator dateTimeComparator = new DateTimeComparator();

    @Test
    public void checkCompareDayMore() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(20, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(-1, actualResult);
    }

    @Test
    public void checkCompareDayLess() {
        DateTime dateTime1 = new DateTime(22, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(20, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(1, actualResult);
    }

    @Test
    public void checkCompareDayEqually() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(0, actualResult);
    }

    @Test
    public void checkCompareMonthMore() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 12, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(-1, actualResult);
    }

    @Test
    public void checkCompareMonthLess() {
        DateTime dateTime1 = new DateTime(15, 12, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(1, actualResult);
    }

    @Test
    public void checkCompareMonthEqually() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(0, actualResult);
    }

    @Test
    public void checkCompareYearMore() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2026, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(-1, actualResult);
    }

    @Test
    public void checkCompareYearLess() {
        DateTime dateTime1 = new DateTime(15, 9, 2026, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(1, actualResult);
    }

    @Test
    public void checkCompareYearEqually() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(0, actualResult);
    }

    @Test
    public void checkCompareHoursMore() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 24, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(-1, actualResult);
    }

    @Test
    public void checkCompareHoursLess() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 24, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(1, actualResult);
    }

    @Test
    public void checkCompareHoursEqually() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(0, actualResult);
    }

    @Test
    public void checkCompareMinutesMore() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 27, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(-1, actualResult);
    }

    @Test
    public void checkCompareMinutesLess() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 27, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(1, actualResult);
    }

    @Test
    public void checkCompareMinutesEqually() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(0, actualResult);
    }

    @Test
    public void checkCompareSecondsMore() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 57);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(-1, actualResult);
    }

    @Test
    public void checkCompareSecondsLess() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 57);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(1, actualResult);
    }

    @Test
    public void checkCompareSecondsEqually() {
        DateTime dateTime1 = new DateTime(15, 9, 2025, 22, 6, 52);
        DateTime dateTime2 = new DateTime(15, 9, 2025, 22, 6, 52);
        int actualResult = dateTimeComparator.compare(dateTime1, dateTime2);

        assertEquals(0, actualResult);
    }

}