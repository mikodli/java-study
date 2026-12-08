
package day21;

import java.time.LocalDate;

public class Reservation {

    private final String id;
    private final String name;
    private final LocalDate date;
    private final int people;

    public Reservation(String id, String name,
                       LocalDate date, int people) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.people = people;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getPeople() {
        return people;
    }

    @Override
    public String toString() {
        return id + "(" + people + ")";
    }
}
