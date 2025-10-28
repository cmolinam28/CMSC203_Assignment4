/*
 * Class: CMSC203 CRN 21332
 * Instructor: Grigoriy Grinberg
 * Description: This class represents a rectangular Plot defined by its (x, y)
 *              coordinates, width, and depth. It provides methods to check
 *              whether two plots overlap or one plot encompasses another.
 * Due: 10/27/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Name: Corina Molina
 */
public class Plot {
	
	//Instance fields
	private int x;
	private int y;
	private int width;
	private int depth;
	
	//Constructors
	
	/**
	 * Default constructor - sets a plot at (0,0) with width = 1 and depth = 1.
	 */
	public Plot() {
		x = 0;
		y = 0;
		width = 1;
		depth = 1; 
	}
	
	/**
	 * Parameterized constructor - creates a plot with the given position and size.
	 * @param x
	 * @param y
	 * @param width
	 * @param depth
	 */
	public Plot(int x, int y, int width, int depth)
	{
		this.x = x;
		this.y = y;
		this.width = width;
		this.depth = depth;
	}
	
	/**
	 * Copy constructor - creates a new Plot using another Plot's data.
	 * @param other
	 */
	
	public Plot(Plot other)
	{
		this.x = other.x;
		this.y = other.y;
		this.width = other.width;
		this.depth = other.depth;
	}
	
	//Getters and Setters
	public int getX() {
		return x;
	}
	
	public void setX(int x) {
		this.x = x;
	}
	
	public int getY() {
		return y;
	}
	
	public void setY(int y) {
		this.y = y;
	}
	
	public int getWidth() {
		return width;
	}
	
	public void setWidth(int width) {
		this.width = width;
	}
	
	public int getDepth() {
		return depth;
	}
	
	public void setDepth(int depth)
	{
		this.depth = depth;
	}
	
	/**
     * Checks if this Plot overlaps with another Plot.
     * Overlap means the plots share some area (not just touch at edges).
     * @param p another Plot to compare with
     * @return true if they overlap, false otherwise
     */
	public boolean overlaps(Plot p) {
		if (p == null) {
			return false;
		}
		
		//Compute this plot's edges
		int leftA = x;
		int rightA = x + width;
		int topA = y;
		int bottomA = y + depth;
		
		//Compute other plot's edges
		int leftB = p.x;
		int rightB = p.x + p.width;
		int topB = p.y;
		int bottomB = p.y + p.depth;
		
		// If one plot is completely to the left, right, above, or below the other
		// they do not overlap.
		if (rightA <= leftB || rightB <= leftA 
				|| bottomA <= topB || bottomB <= topA) {
			return false;
		}else {
			return true;
		}
		
	}
	
	public boolean encompasses(Plot p) {
	    if (p == null) return false;
	    return p.getX() >= x &&
	           p.getY() >= y &&
	           p.getX() + p.getWidth() <= x + width &&
	           p.getY() + p.getDepth() <= y + depth;
	}
	
	/**
     * Returns a string representation of this Plot in the format:
     * "x,y,width,depth" (no spaces).
     * @return the plot information as a string
     */
	@Override
	public String toString()
	{
		return x + "," + y + "," + width + "," + depth;
	}
	

}
