import static org.testng.AssertJUnit.assertTrue;
import static org.testng.internal.junit.ArrayAsserts.assertArrayEquals;

import org.testng.annotations.Test;

public class AviaSoulsTest {

    @Test

    public void shouldSortFoundTicketsByPrice() {
        AviaSouls manager = new AviaSouls();
        Ticket expensive = new Ticket("LED", "SVO", 5000, 600, 780);
        Ticket middle = new Ticket("LED", "SVO", 4000, 520, 660);
        Ticket cheap = new Ticket("LED", "SVO", 3000, 660, 840);
        Ticket otherRoune = new Ticket("LED", "KZN", 1500, 420, 600);

        manager.add(expensive);
        manager.add(middle);
        manager.add(cheap);
        manager.add(otherRoune);

        Ticket[] expexted = {
                cheap,
                middle,
                expensive
        };
        Ticket[] actual = manager.search("LED", "SVO");
        assertArrayEquals(expexted, actual);
    }

    @Test
    public void shouldSortFoundTicketsByFlightTime() {
        AviaSouls manager = new AviaSouls();

        Ticket slow = new Ticket("LED", "SVO", 5000, 600, 780);
        Ticket fast = new Ticket("LED", "SVO", 3000, 700, 840);
        Ticket otherRoute = new Ticket("LED", "KZN", 1500, 420, 600);

        manager.add(slow);
        manager.add(fast);
        manager.add(otherRoute);

        Ticket[] expexted = {
                fast,
                slow
        };

        Ticket[] actual = manager.searchAndSortBy(
                "LED",
                "SVO",
                new TicketTimeComparator()
        );

        assertArrayEquals(expexted, actual);
    }

    @Test
    public void shouldReturnEmptyArryaIfRouteNotFound() {
        AviaSouls manager = new AviaSouls();

        manager.add(new Ticket("LED", "SVO", 5000, 600, 780));
        Ticket[] expexted = {};
        Ticket[] actual = manager.search("LED", "KZN");

        assertArrayEquals(expexted, actual);
    }

    @Test
    public void shouldCompareTicketByPrice() {
        Ticket cheap = new Ticket("LED", "SVO", 3000, 660, 840);
        Ticket expensive = new Ticket("LED", "SVO", 5000, 600, 780);

        assertTrue(cheap.compareTo(expensive) < 0);
        assertTrue(expensive.compareTo(cheap) > 0);
    }

    @Test
    public void shouldCompareToTicketbyFlightTime() {

        TicketTimeComparator comparator = new TicketTimeComparator();

        Ticket fast = new Ticket("LED", "SVO", 3000, 700, 840);
        Ticket slow = new Ticket("LED", "SVO", 5000, 600, 780);

        assertTrue(comparator.compare(fast, slow) < 0);
        assertTrue(comparator.compare(slow, fast) > 0);

    }

}
