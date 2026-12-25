package SystemAndMain;

import java.io.File;
import java.util.Locale;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

import Comparator.PriceComparator;
import Is_A_Classes.*;

/**
 * Central system class managing properties, bookings, file I/O, and listeners.
 */
public class WorkSystem {

	private static final String PROPERTY_FILE = "properties.txt";
	private static final String BOOKING_FILE = "bookings.txt";

	private static Set<Property> properties = new HashSet<>();
	private static GenericStorage<Booking> bookings = new GenericStorage<>();
	private static ArrayList<PropertyListener> listeners = new ArrayList<>();

	public static void addListener(PropertyListener listener) {
		listeners.add(listener);
	}

	private static void notifyListeners(String message) {
		listeners.forEach(l -> l.onSystemChanged(message));
	}

	/**
	 * Adds a property and saves it to file.
	 * @param p property to add
	 * @return true if added successfully
	 * @throws DuplicatePropertyException if property ID already exists
	 */
	public static boolean addProperty(Property p) throws DuplicatePropertyException {
		if (isPropertyExists(p.getPropertyId())) {
			throw new DuplicatePropertyException("Property ID " + p.getPropertyId() + " already exists!");
		}
		if (properties.add(p)) {
			savePropertiesToFile(PROPERTY_FILE);
			notifyListeners("Property " + p.getPropertyId() + " added.");
			return true;
		}
		return false;
	}

	public static boolean removeProperty(int id) {
		Iterator<Property> it = properties.iterator();
		while (it.hasNext()) {
			if (it.next().getPropertyId() == id) {
				it.remove();
				savePropertiesToFile(PROPERTY_FILE);
				notifyListeners("Property " + id + " removed.");
				return true;
			}
		}
		return false;
	}
	
	public static boolean cancelBooking(int id) {
	    Iterator<Booking> it = bookings.getAll().iterator();

	    while (it.hasNext()) {
	        if (it.next().getBookingId() == id) {
	            it.remove();
	            notifyListeners("Booking " + id + " cancelled.");
	            return true;
	        }
	    }
	    return false;
	}
	
	public static void addBooking(Booking b) {
		bookings.add(b);
		notifyListeners("New booking added.");
	}

	public static Property searchProperty(int id) {
		Iterator<Property> it = properties.iterator();
		while (it.hasNext()) {
			Property p = it.next();
			if (p.getPropertyId() == id) {
				return p;
			}
		}
		return null;
	}

	public static String displayAllProperties() {
		return GenericStorage.displayCollection(properties);
	}
	
	public static String displayAllBookings() {
		return GenericStorage.displayCollection(bookings.getAll());
	}

	public static String displayPropertiesSortedById() {
		TreeSet<Property> sorted = new TreeSet<>(properties);
		return GenericStorage.displayCollection(sorted);
	}

	public static String displayPropertiesSortedByPrice() {
		TreeSet<Property> sorted = new TreeSet<>(new PriceComparator());
		sorted.addAll(properties);
		return GenericStorage.displayCollection(sorted);
	}

	public static double calculateAveragePrice() {
		if (properties.isEmpty()) {
			return 0;
		}
		double totalPrice = 0;
		for (Property p : properties) {
			totalPrice += p.getBasePrice();
		}
		return totalPrice / properties.size();
	}

	/**
	 * Reads @EntityInfo annotation metadata from an object.
	 * @param obj target object
	 * @return formatted metadata string
	 */
	public static String getEntityInfo(Object obj) {
		if (obj.getClass().isAnnotationPresent(EntityInfo.class)) {
			EntityInfo info = obj.getClass().getAnnotation(EntityInfo.class);
			return "[" + info.category() + " v" + info.version() + "]";
		}
		return "";
	}

	// Uses-a (Dependency)
	public static String formatReceipt(Booking b) {
		return "====== RECEIPT ======\n"
				+ getEntityInfo(b) + "\n"
				+ b.toString()
				+ "=====================\n";
	}

	public static boolean readPropertiesFromFile(String fileName) {
		File file = new File(fileName);
		if (!file.exists() || !file.isFile() || !file.canRead()) {
			return false;
		}

		try (Scanner input = new Scanner(file)) {
			input.useLocale(Locale.US);
			while (input.hasNext()) {
				String type = input.next();
				int id = input.nextInt();
				String city = input.next();
				String street = input.next();
				double price = input.nextDouble();

				if (type.equalsIgnoreCase("House")) {
					int rooms = input.nextInt();
					boolean pool = input.nextBoolean();
					properties.add(new House(id, city, street, price, rooms, pool));
				} else if (type.equalsIgnoreCase("HotelRoom")) {
					String roomType = input.next();
					properties.add(new HotelRoom(id, city, street, price, roomType));
				}
			}
			return true;
		} catch (Exception e) {
		    e.printStackTrace();
			return false;
		}
	}

	public static boolean savePropertiesToFile(String fileName) {
		File file = new File(fileName);
		try (PrintWriter output = new PrintWriter(file)) {
			for (Property p : properties) {
				output.println(p.toFileString());
			}
			return true;
		} catch (FileNotFoundException e) {
			return false;
		}
	}


	public static boolean readBookingsFromFile(String fileName) {
	    File file = new File(fileName);
	    if (!file.exists() || !file.isFile() || !file.canRead()) {
	        return false;
	    }

	    try (Scanner input = new Scanner(file)) {
	        while (input.hasNextLine()) {
	            String line = input.nextLine().trim();
	            if (line.isEmpty()) {
	                continue;
	            }
	            String[] parts = line.split("\\|");
	            if (parts.length == 4) {
	                int bookingId = Integer.parseInt(parts[0]);
	                String guestName = parts[1];
	                int nights = Integer.parseInt(parts[2]);
	                int propId = Integer.parseInt(parts[3]);

	                Booking b = new Booking();
	                b.setBookingId(bookingId);
	                b.setGuestName(guestName);
	                b.setNights(nights);
	                b.setProperty(searchProperty(propId));
	                bookings.add(b);
	            }
	        }
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}

	public static boolean saveBookingsToFile() {
	    File file = new File(BOOKING_FILE);
	    try (PrintWriter output = new PrintWriter(file)) {
	        for (Booking b : bookings.getAll()) {
	            output.println(b.toFileString());
	        }
	        return true;
	    } catch (FileNotFoundException e) {
	        return false;
	    }
	}

	public static boolean isPropertyExists(int id) {
		return searchProperty(id) != null;
	}
	
	public static boolean isBookingExists(int id) {
	    for (Booking b : bookings.getAll()) {
	        if (b.getBookingId() == id) {
	            return true;
	        }
	    }
	    return false;
	}

	/**
	 * Clears in-memory collections for isolated JUnit tests.
	 */
	public static void clearAll() {
		properties.clear();
		bookings.clear();
		listeners.clear();
	}
}