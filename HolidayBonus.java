/*
 * Class: CMSC203 
 * Instructor: Grigoriy Grinberg
 * Description: 
 * This is an utility class that will calculate holiday bonuses from a two dimensional ragged 
 * array of doubles which represent the sales for each store in each category.
 * 
 * Due: 11/17/2025
 * Platform/compiler: Windows
 * I pledge that I have completed the programming assignment independently.
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Ahnaf Ahmed
*/

/**
 * This is an utility class that will calculate holiday bonuses from a two dimensional ragged 
 * array of doubles which represent the sales for each store in each category.
 * 
 * <p>
 * It will also take in bonus amount for the store with the highest sales in a category, 
 * the bonus amount for the store with the lowest sales in a category and 
 * the bonus amount for all other stores.
 * </p>
 * 
 * @author Ahnaf Ahmed
 * @version 11/04/2025
 * */

public class HolidayBonus 
{
	/**
	 * Amount of bonus that the retail store with the highest amount sold in a
	 * category will receive. 
	 * */
	private static final double MAX_BONUS = 5000.0;
	/**
	 * Amount of bonus that the retail store with neither the highest or the 
	 * lowest amount sold in a category will receive. 
	 * */
	private static final double MEDIUM_BONUS = 2000.0;
	/**
	 * Amount of bonus that the retail store with the lowest amount sold in a
	 * category will receive. 
	 * */
	private static final double MIN_BONUS = 1000.0;
	
	
	/**
	 * Calculates the holiday bonus for all stores.
	 * 
	 * @param data The two dimensional array of sales data.
	 * 
	 * @return An array of holiday bonuses for all stores.
	 * */
	public static double[] calculateHolidayBonus(double[][] data)
	{	
		if (data == null) // Given array is empty.
		{
			return new double[0];
		}
			
		double[] bonuses = new double[data.length];
			
		// Finding the total number of sales categories,
		// so we can avoid out of bounds error.
		int maxCatNum = 0;
		
		for (int row = 0; row < data.length; row++)
		{
			if (data[row] != null && data[row].length > maxCatNum)
			{
				maxCatNum = data[row].length;
			}
		}
	
		// Calculating bonuses.
		// The category # is a column and store # is a row in the array.
		
		for (int category = 0; category < maxCatNum; category++) // Column.
		{
			int lowestSale = TwoDimRaggedArrayUtility.getLowestInColumnIndex(data, category);
			int highestSale = TwoDimRaggedArrayUtility.getHighestInColumnIndex(data, category);
			
			// How much bonus a store earns for sales from the category.
			
			for (int store = 0; store < data.length; store++) // Row.
			{
				// The store did not make any sale.
				if (data[store] == null)
				{
					bonuses[store] += 0;
				}
				// The store did not make any sale from this category.
				else if (category >= data[store].length) 
				{
					bonuses[store] += 0.0;
				}
				else if (data[store][category] < 0)
				{
					bonuses[store] += 0;				// No bonus for negative sales.
				}
				else if (store == highestSale) 		// Store made the highest sale.
				{
					bonuses[store] += MAX_BONUS;
				}
				else if (store == lowestSale) 		// Store made the lowest sale.
				{
					bonuses[store] += MIN_BONUS; 
				}
				else 								// Store made medium sale.
				{
					bonuses[store] += MEDIUM_BONUS;
				}
			}
		}
		
		return bonuses;
	}
	
	/**
	 * Calculates the total holiday bonus for all stores.
	 * 
	 * @param data The two dimensional array of sales data.
	 * 
	 * @return The total holiday bonus for all stores.
	 * */
	public static double calculateTotalHolidayBonus(double[][] data)
	{
		double totalBonus = 0.0;
		
		double[] bonuses = calculateHolidayBonus(data);
		
		for (int i = 0; i < bonuses.length; i++)
		{
			totalBonus += bonuses[i];
		}
		
		return totalBonus;
	}
}






















