/*
 * Class: CMSC203 CRN 21332
 * Instructor: Grigoriy Grinberg
 * Description: ManagementCompany class that manages up to 5 Property objects.
 *              It validates plots, detects overlaps, calculates total and highest rent,
 *              and integrates with GUI and JUnit tests.
 * Due: 10/27/2025
 * Platform/compiler: Eclipse IDE / JavaFX GUI
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Student Name: Corina Molina
 */

public class ManagementCompany {
	
	//Constants
	public static final int MAX_PROPERTY = 5;
	public static final int MGMT_WIDTH = 10;
	public static final int MGMT_DEPTH = 10;
	
	//Attributes
	private String name;
	private String taxID;
	private double mgmFeePer;
	private Property[] properties;
	private Plot plot;
	private int numberOfProperties;
	
	//Constructors 
	public ManagementCompany() {
	    this("", "", 0.0, 0, 0, MGMT_WIDTH, MGMT_DEPTH);
	}
	
	
	public ManagementCompany(String name, String taxID, double mgmFeePer) {
	    this(name, taxID, mgmFeePer, 0, 0, MGMT_WIDTH, MGMT_DEPTH);
	}
	
	public ManagementCompany(String name, String taxID, double mgmFeePer,
							int x, int y, int width, int depth) {
		this.name = name;
		this.taxID = taxID;
		this.mgmFeePer = mgmFeePer;
		this.plot = new Plot(x, y, width, depth);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = 0;
	}
	
	public ManagementCompany(ManagementCompany other) {
	    this(other.name, other.taxID, other.mgmFeePer,
	         other.plot.getX(), other.plot.getY(),
	         other.plot.getWidth(), other.plot.getDepth());
	    for (int i = 0; i < other.numberOfProperties; i++) {
	        this.properties[i] = new Property(other.properties[i]); // deep copy
	    }
	    this.numberOfProperties = other.numberOfProperties;
	}
	
	//Methods
	public int addProperty(Property p) {
		if(numberOfProperties >= MAX_PROPERTY)
			return -1;
		if(p == null)
			return -2;
		if(!plot.encompasses(p.getPlot()))
			return -3;
		
		for(int i = 0; i < numberOfProperties; i++) {
			if(properties[i] != null && properties[i].getPlot().overlaps(p.getPlot())) {
				return -4;
			}
			
		}
		properties[numberOfProperties] = new Property(p);
		numberOfProperties++;
		return numberOfProperties - 1;
		
	}
	
	public int addProperty(String name, String city, double rent, String owner) {
		 return addProperty(new Property(name, city, rent, owner));
	}
	
	public int addProperty(String name, String city, double rent, String owner,
			    			int x, int y, int width, int depth) {
		return addProperty(new Property(name, city, rent, owner, x, y, width, depth));
	}
	
	public double getTotalRent() {
		double total = 0.0;
		
		for(int i = 0; i < numberOfProperties; i++) {
			if(properties[i] != null) {
				total += properties[i].getRentAmount();
			}
		}
		
		return total;
	}
	
	public Property getHighestRentProperty()
	{
		if(numberOfProperties == 0)
			return null;
		
		Property maxIdx = properties[0];
		for(int i = 1; i < numberOfProperties; i++) {
			if(properties[i] != null &&
				properties[i].getRentAmount() > maxIdx.getRentAmount()) {
				maxIdx = properties[i];
			}
		}
		
		return maxIdx;
	}
	
	public Property removeLastProperty() {
		if(numberOfProperties == 0)
			return null;
		
		Property removed = properties[numberOfProperties - 1];
	    properties[numberOfProperties - 1] = null;
	    numberOfProperties--;
	    return removed;
		
	}
	
	//Boolean Methods
	public boolean isPropertiesFull() {
		return (numberOfProperties == MAX_PROPERTY);
	}
	
	public int getPropertiesCount() {
		return numberOfProperties;
	}
	
	public boolean isManagementFeeValid() {
		return (mgmFeePer >= 0 && mgmFeePer <= 100);
	}
	
	//Getters
	public Plot getPlot() {
		return plot;
	}
	
	public String getName() {
		return name;
	}
	
	public String getTaxID() {
		return taxID;
	}
	
	public double getMgmFeePer() {
		return mgmFeePer;
	}
	
	//toString Method
	@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    sb.append("List of the properties for ").append(name)
	      .append(", taxID: ").append(taxID).append("\n");

	    sb.append("______________________________________________________\n");

	    for (int i = 0; i < numberOfProperties; i++) {
	        if (properties[i] != null) {
	            sb.append(properties[i].toString()).append("\n");
	        }
	    }

	    sb.append("______________________________________________________\n");
	    sb.append("\n"); // <-- REQUIRED blank line before the fee line

	    double totalFee = getTotalRent() * (mgmFeePer / 100.0);
	    sb.append(" total management Fee: ")
	      .append(String.format("%.2f", totalFee));

	    return sb.toString();
	}

}
