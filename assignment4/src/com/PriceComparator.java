package com;

import java.util.Comparator;

/**
 * Comparator for sorting hotels by lowest price per night
 */
public class PriceComparator implements Comparator<Hotel> {
	
	// compare two hotels by their prices per night in ascending order
	// 1st param is hotel1
	// 2nd param is hotel2
	// itll return negative if the first hotel is cheaper, positive if its more expensive. And if same price, it'll be 0
    @Override
    public int compare(Hotel hotel1, Hotel hotel2) {
        return Double.compare(hotel1.getPricePerNight(), hotel2.getPricePerNight());
    }
}