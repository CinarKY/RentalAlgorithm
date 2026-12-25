package Is_A_Classes;

public class PropertyAddress {
	private String city;
	private String street;

	public PropertyAddress() {
		this.city = "Unknown";
		this.street = "Unknown";
	}

	public PropertyAddress(String city, String street) {
		this.city = city;
		this.street = street;
	}

	public String toFileString() {
		return city + " " + street;
	}

	@Override
	public String toString() {
		return street + ", " + city;
	}
}