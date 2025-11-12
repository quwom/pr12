package Task_5;

import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;

public class Potato implements Comparable<Potato> {

    public final int id;

    /**
     * Масса
     */
    public final int weight;

    /**
     * Длина
     */
    public final int length;

    /**
     * Ширина
     */
    public final int girth;

    public Potato(int id, int weight, int length, int girth) {
        this.id = id;
        this.weight = weight;
        this.length = length;
        this.girth = girth;
    }

    private int calculateAlpha(Potato o) {
        return (int) (0.5 * o.weight + 0.65 * o.length + 0.8 * o.girth);
    }

    @Override
    public int compareTo(Potato o) {
        // Сравните картофелины по альфа характеристике
        return Integer.compare(calculateAlpha(this), calculateAlpha(o));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Potato potato = (Potato) o;
        return id == potato.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Potato{" +
                "id=" + id +
                ", weight=" + weight +
                ", length=" + length +
                ", girth=" + girth +
                '}';
    }
}
