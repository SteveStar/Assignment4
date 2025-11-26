package com;

// rep the hotel with a name, its star rating and the price per night.
public class Hotel implements Comparable<Hotel> {
    private String name;
    private int starRating;
    private double pricePerNight;
    
    
     // constructor to create a Hotel object
     // 1st param name The name of the hotel
     // 2nd param starRating The star rating (1-5)
     // 3rd param pricePerNight The price per night
    public Hotel(String name, int starRating, double pricePerNight) {
        this.name = name;
        this.starRating = starRating;
        this.pricePerNight = pricePerNight;
    }
    
    // we have our getters here
    public String getName() { return name; }
    public int getStarRating() { return starRating; }
    public double getPricePerNight() { return pricePerNight; }
    
     //@param other The other hotel to compare to
     //@return Negative if this comes before other, positive if after, 0 if equal

    // first its organized by star rating, then name, which is alphabetical
    
    @Override
    public int compareTo(Hotel other) {
        // First compare by star rating (higher stars first)
        int starComparison = Integer.compare(other.starRating, this.starRating);
        if (starComparison != 0) {
            return starComparison;
        }
        // if same star rating, we'll instead compare by name alphabetically
        return this.name.compareTo(other.name);
    }

     // string representation of the hotel for display
     // return formatted string with the hotel details

    @Override
    public String toString() {
        return String.format("%s (%d stars) - $%.2f per night", name, starRating, pricePerNight);
    }
    
     // formats for file output
     // itll return string in format as: name, starRating, pricePerNight
    public String toFileFormat() {
        return String.format("%s,%d,%.2f", name, starRating, pricePerNight);
    }
}