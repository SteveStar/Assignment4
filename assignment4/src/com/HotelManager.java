package com;

import java.io.*;
import java.util.*;

// manages the hotels and handles the file operations
public class HotelManager {
    private List<Hotel> hotels;
    private PriceComparator priceComparator;
    
    // constructor initializing the hotel list and comparator
    public HotelManager() {
        this.hotels = new ArrayList<>();
        this.priceComparator = new PriceComparator();
    }
    
    // creating the hotels txt
    private void createSampleHotelsFile() {
        File file = new File("Hotels.txt");
        if (!file.exists()) {
            try (PrintWriter writer = new PrintWriter(new FileWriter("Hotels.txt"))) {
                writer.println("Large Plaza Hotel,5,299.99");
                writer.println("Underwater Suite Hotel,4,189.50");
                writer.println("Mountain Resort Hotel,3,129.00");
                writer.println("Royal Hotel,5,399.00");
                writer.println("City Hotel,4,159.75");
                writer.println("Garden Hotel,3,119.99");
                writer.println("Steve Hotel,5,349.50");
                writer.println("Fancy Hotel,4,179.25");
                System.out.println("Hotels.txt file created with 8 hotels");
            } catch (IOException e) {
                System.err.println("Error creating sample file: " + e.getMessage());
            }
        }
    }
    
    // read the data from the Hotels.txt file
    // returns true if it worked, false if an error occurred
    public boolean readHotelsFromFile() {
    	createSampleHotelsFile();
        try (BufferedReader reader = new BufferedReader(new FileReader("Hotels.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // if there are any empty lines, it skips them
                if (line.trim().isEmpty()) continue;
                
                // split by command parse the data
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0].trim();
                    int stars = Integer.parseInt(parts[1].trim());
                    double price = Double.parseDouble(parts[2].trim());
                    
                    hotels.add(new Hotel(name, stars, price));
                }
            }
            return true;
            // catching
        } catch (FileNotFoundException e) {
            System.err.println("Error: Hotels.txt file not found.");
            return false;
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return false;
        } catch (NumberFormatException e) {
            System.err.println("Error: Invalid number format in file.");
            return false;
        }
    }

    // saves the current hotel list to Sorted.txt
    // similar to above, returns true if successful, false if there was an error
    public boolean saveHotelsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("Sorted.txt"))) {
            for (Hotel hotel : hotels) {
                writer.println(hotel.toFileFormat());
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
            return false;
        }
    }
    
    // sorting hotels by ordering by star rating and then name
    public void sortByNaturalOrder() {
        Collections.sort(hotels);
    }
    
    // sorting the hotels by price, lowest is first
    public void sortByPrice() {
        Collections.sort(hotels, priceComparator);
    }

    // get the list of hotels and they're returned
    public List<Hotel> getHotels() {
        return hotels;
    }
    
    // get string rep of all the hotels, return list of hotel strings
    public List<String> getHotelStrings() {
        List<String> hotelStrings = new ArrayList<>();
        for (Hotel hotel : hotels) {
            hotelStrings.add(hotel.toString());
        }
        return hotelStrings;
    }
    
    // print hotels to output
    public void printHotels(String title) {
        System.out.println("=== " + title + " ===");
        for (Hotel hotel : hotels) {
            System.out.println(hotel);
        }
        System.out.println();
    }
}