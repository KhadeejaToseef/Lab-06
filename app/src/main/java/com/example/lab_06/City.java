package com.example.lab_06;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    /** The name of the city. */
    private String city;

    /** The province the city belongs to. */
    private String province;

    /**
     * Constructor for City.
     * @param city The city name.
     * @param province The province name.
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     * @return The city name.
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the province name.
     * @return The province name.
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another by name.
     * @param o The other city object.
     * @return Comparison result.
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Checks equality based on city name and province.
     * @param o The object to compare.
     * @return True if equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return this.city.equals(other.city) && this.province.equals(other.province);
    }

    /**
     * Returns hash code based on city name and province.
     * @return Hash code.
     */
    @Override
    public int hashCode() {
        return 31 * city.hashCode() + province.hashCode();
    }
}