package SystemAndMain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Is_A_Classes.HotelRoom;
import Is_A_Classes.House;
import Is_A_Classes.Property;

/**
 * JUnit 5 tests for WorkSystem and Booking business logic.
 */
public class WorkSystemTest {

	@BeforeEach
	void setUp() {
		WorkSystem.clearAll();
	}

	@Test
	void testAddPropertyValid() throws DuplicatePropertyException {
		Property house = new House(101, "Ankara", "Cankaya", 1200.0, 3, true);
		boolean added = WorkSystem.addProperty(house);

		assertTrue(added, "Adding a new valid property should return true.");
		assertNotNull(WorkSystem.searchProperty(101), "Added property should be found by ID.");
	}

	@Test
	void testAddPropertyDuplicateThrowsException() throws DuplicatePropertyException {
		Property first = new House(101, "Ankara", "Cankaya", 1200.0, 3, true);
		Property duplicate = new HotelRoom(101, "Istanbul", "Taksim", 800.0, "Single");

		WorkSystem.addProperty(first);

		assertThrows(DuplicatePropertyException.class, () -> {
			WorkSystem.addProperty(duplicate);
		}, "Adding a property with an existing ID should throw DuplicatePropertyException.");
	}

	@Test
	void testCalculateAveragePrice() throws DuplicatePropertyException {
		assertEquals(0.0, WorkSystem.calculateAveragePrice(), 0.001,
				"Average price of empty property list should be 0.0.");

		WorkSystem.addProperty(new House(1, "Ankara", "Bilkent", 1000.0, 2, false));
		WorkSystem.addProperty(new HotelRoom(2, "Ankara", "Kizilay", 2000.0, "Double"));

		assertEquals(1500.0, WorkSystem.calculateAveragePrice(), 0.001,
				"Average price of 1000.0 and 2000.0 should be 1500.0.");
	}

	@Test
	void testBookingSetNightsAndTotalPrice() {
		Property room = new HotelRoom(202, "Baku", "Nizami", 200.0, "Double");
		Booking booking = new Booking();
		booking.setProperty(room);
		booking.setNights(3);

		// HotelRoom adds a 50.0 nightly service fee: (200 + 50) * 3 = 750.0
		assertEquals(750.0, booking.getBookingTotal(), 0.001,
				"Total price should include HotelRoom service fee.");
	}

	@Test
	void testBookingSetNightsInvalidThrowsException() {
		Booking booking = new Booking();

		assertThrows(IllegalArgumentException.class, () -> {
			booking.setNights(0);
		}, "Zero nights should throw IllegalArgumentException.");

		assertThrows(IllegalArgumentException.class, () -> {
			booking.setNights(-2);
		}, "Negative nights should throw IllegalArgumentException.");
	}
}