/*
 * Class: CMSC203 CRN 21332
 * Instructor: Grigoriy Grinberg
 * Description: This class represents a Property with its name, city, owner,
 *              rent amount, and a Plot object that defines its location and size.
 *              It supports constructors, getters, setters, and a toString method.
 * Due: 10/27/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Name: Corina Molina
 */
public class Property {
	
	//Instance fields
	private String propertyName;
	private String city;
	private String owner;
	private double rentAmount;
	private Plot plot;
	
	//Constructors
	
	/**
     * Default constructor that initializes empty values and a default plot (0,0,1,1)
     */
	public Property() {
		this.propertyName = "";
		this.city = "";
		this.owner = "";
		this.rentAmount = 0.0;
		this.plot = new Plot(0, 0, 1, 1);
	}
	
	/**
     * Constructor that initializes property name, city, rent amount, and owner.
     * Creates a default plot at (0,0) with width=1 and depth=1.
     * 
     * @param propertyName The name of the property
     * @param city The city where the property is located
     * @param rentAmount The rent amount of the property
     * @param owner The name of the property owner
     */
	public Property(String propertyName, String city, double rentAmount, String owner) {
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		this.plot = new Plot(0, 0, 1, 1);
	}

	/**
     * Constructor that initializes all attributes, including plot coordinates and size.
     * 
     * @param propertyName The name of the property
     * @param city The city where the property is located
     * @param rentAmount The rent amount of the property
     * @param owner The name of the property owner
     * @param x The x coordinate of the plot
     * @param y The y coordinate of the plot
     * @param width The width of the plot
     * @param depth The depth of the plot
     */
	public Property (String propertyName, String city, double rentAmount, String owner,
					int x, int y, int width, int depth) {
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		this.plot = new Plot(x, y, width, depth);
	}
	
	/**
     * Copy constructor that makes a deep copy of another Property.
     * 
     * @param other The Property object to copy
     */
	public Property(Property other) {
		if(other == null) {
			this.propertyName = "";
			this.city = "";
			this.rentAmount = 0.0;
			this.owner = "";
			this.plot = new Plot(0, 0, 1, 1);
		} else {
			this.propertyName = other.propertyName;
			this.city = other.city;
			this.rentAmount = other.rentAmount;
			this.owner = other.owner;
			this.plot = new Plot(other.plot);  // deep copy to prevent privacy leak
		}
	}
	
	//Getters
	public String getPropertyName() {
		return propertyName;
	}
	
	public String getCity() {
		return city;
	}
	
	public double getRentAmount() {
		return rentAmount;
	}
	
	public String getOwner() {
		return owner;
	}
	
	public Plot getPlot() {
		return new Plot(plot); //return a copy
	}
	
	//Setters
	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;		
	}
	
	public void setCity(String city) {
		this.city = city;
	}
	
	public void setRentAmount(double rentAmount) {
		this.rentAmount = rentAmount;
	}
	
	public void setOwner(String owner) {
		this.owner = owner;
	}
	
	 /**
     * Sets new dimensions for the property plot.
     * @param x The new x coordinate
     * @param y The new y coordinate
     * @param width The new width
     * @param depth The new depth
     */
	public void setPlot(int x, int y, int width, int depth) {
		this.plot.setX(x);
		this.plot.setY(y);
		this.plot.setWidth(width);
		this.plot.setDepth(depth);
	}

	/**
     * Returns a string representation of the property in the format:
     * propertyName,city,owner,rentAmount
     */
    @Override
    public String toString() {
    	return propertyName + "," + city + "," + owner + "," + rentAmount;
    }
}
