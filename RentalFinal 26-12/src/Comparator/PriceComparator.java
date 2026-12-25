package Comparator;

import java.util.Comparator;
import Is_A_Classes.Property;

public class PriceComparator implements Comparator<Property> {

	@Override
	public int compare(Property p1, Property p2) {
		int priceComp = Double.compare(p1.getBasePrice(), p2.getBasePrice());
		if (priceComp != 0) {
			return priceComp;
		}
		return Integer.compare(p1.getPropertyId(), p2.getPropertyId());
	}
}