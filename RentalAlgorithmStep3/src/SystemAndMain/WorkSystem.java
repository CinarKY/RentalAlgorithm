package SystemAndMain;

import java.io.File;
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

public class WorkSystem {

	private static final String PROPERTY_FILE = "properties.txt";
	private static final String BOOKING_FILE = "bookings.txt";

	private static Set<Property> properties = new HashSet<>();
	private static ArrayList<Booking> bookings = new ArrayList<>();

	public static boolean addProperty(Property p) {
		if (properties.add(p)) {
			savePropertiesToFile(PROPERTY_FILE);
			return true;
		}
		return false;
	}

	public static boolean removeProperty(int id) {
		Iterator<Property> it = properties.iterator();
		while (it.hasNext()) {
			if (it.next().getPropertyId() == id) {
				it.remove(); // Güvenli silme
				savePropertiesToFile(PROPERTY_FILE); // txt dosyasını güncelle
				return true;
			}
		}
		return false;
	}

	public static void addBooking(Booking b) {
		bookings.add(b);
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
		if (properties.isEmpty()) {
			return "No properties to display.\n";
		}
		String out = "";
		Iterator<Property> it = properties.iterator();
		while (it.hasNext()) {
			out += it.next().toString() + "\n";
		}
		return out;
	}

	public static String displayPropertiesSortedById() {
		if (properties.isEmpty()) {
			return "No properties to display.\n";
		}
		String out = "";
		TreeSet<Property> sorted = new TreeSet<>(properties);
		for (Property p : sorted) {
			out += p.toString() + "\n";
		}
		return out;
	}

	public static String displayPropertiesSortedByPrice() {
		if (properties.isEmpty()) {
			return "No properties to display.\n";
		}
		String out = "";
		TreeSet<Property> sorted = new TreeSet<>(new PriceComparator());
		sorted.addAll(properties);
		for (Property p : sorted) {
			out += p.toString() + "\n";
		}
		return out;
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

	// Uses-a (Dependency)
	public static String formatReceipt(Booking b) {
		return "====== RECEIPT ======\n" + b.toString() + "=====================\n";
	}

	public static boolean readPropertiesFromFile(String fileName) {
		File file = new File(fileName);
		if (!file.exists() || !file.isFile() || !file.canRead()) {
			return false;
		}

		try (Scanner input = new Scanner(file)) {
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

	public static boolean saveBookingsToFile() {
		File file = new File(BOOKING_FILE);
		try (PrintWriter output = new PrintWriter(file)) {
			for (Booking b : bookings) {
				output.println(b.toString());
				output.println("---------------------------");
			}
			return true;
		} catch (FileNotFoundException e) {
			return false;
		}
	}
	
	public static boolean isPropertyExists(int id) {
		return searchProperty(id) != null;
	}
	
}