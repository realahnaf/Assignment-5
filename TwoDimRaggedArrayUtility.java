/*
 * Class: CMSC203 
 * Instructor: Grigoriy Grinberg
 * Description: 
 * This is an utility class used to manipulate a two dimensional ragged array of doubles
 * with a maximum of 10 rows and 10 columns.
 * 
 * Due: 11/17/2025
 * Platform/compiler: Windows
 * I pledge that I have completed the programming assignment independently.
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Ahnaf Ahmed
*/

import java.io.*;
import java.util.Scanner;

/**
 * This is an utility class used to manipulate a two dimensional ragged array of doubles
 * with a maximum of 10 rows and 10 columns.
 * 
 * <p>
 * The two dimensional ragged array represents the sales report of all the stores under 
 * a district. The utility accommodates for both positive and negative numbers.
 * </p>
 * 
 * @author Ahnaf Ahmed
 * @version 11/04/2025
 * */

public final class TwoDimRaggedArrayUtility 
{
	/**
	 * Reads from a file and returns a ragged array of doubles. 
	 * 
	 * <p>
	 * The maximum rows is 10 and the maximum columns for each row is 10.
	 * Each row in the file is separated by a new line and each element in a row is
	 * separated by a space.
	 * </p>
	 * 
	 * @param file The file to read data from.
	 * 
	 * @return A two dimensional ragged array of doubles (depending on data)  
	 * if the file is not empty, else returns null if the file is empty.
	 * 
	 * @throws FileNotFoundException If file is not found.
	 * */
	
	// The Javadoc suggestion was used to implement this method.
	
	public static double[][] readFile(File file) throws FileNotFoundException
	{
		// File doesn't exist.
		if (!file.exists())
		{
			return null;
		} 
		
		Scanner fileScanner = new Scanner(file);
		
		// File is empty.
		if (!fileScanner.hasNext()) 
		{
			fileScanner.close();
			return null;
		}
		
		// File has some content.
		final int MAX_ROWS = 10;
		final int MAX_COLS = 10;
		double[][] raggedArray = new double[MAX_ROWS][];
		
		int actualRows = 0; // Number of lines in the file.
		
		while (fileScanner.hasNext() && actualRows < MAX_ROWS)
		{
			String line = fileScanner.nextLine();
			String[] tokens = line.strip().split(" ");
			
			// Number of data per line.
			int actualCols = tokens.length < MAX_COLS ? tokens.length : MAX_COLS;
			
			// A line has the sales data of a store.
			double [] storeSales = new double[actualCols];
			
			for (int i = 0; i < storeSales.length; i++)
			{
				storeSales[i] = Double.parseDouble(tokens[i]);
			}

			raggedArray[actualRows] = storeSales;
			actualRows++;	
		}
		
		fileScanner.close();
		
		// Current array doesn't have any empty rows.
		if (actualRows == MAX_ROWS)
		{
			return raggedArray;
		}
		
		// Current array has some empty rows.
		double[][] resizedRaggedArray = new double[actualRows][];
		
		for (int i = 0; i < actualRows; i++)
		{
			resizedRaggedArray[i] = raggedArray[i];
		}
		
		return resizedRaggedArray;	
	}
	
	/**
	 * Writes the ragged array of doubles into the file.
	 * 
	 * <p>
	 * Each row is on a separate line within the file and each data is separated by a space.
	 * </p>
	 * 
	 * @param data A two dimensional array containing sales data.
	 * @param outputFile The file to store the data.
	 * 
	 * @throws FileNotFoundException If file is not found.
	 * */
	public static void writeToFile(double[][] data, File outputFile) throws FileNotFoundException
	{
		if (data == null)
		{
			System.out.println("Error: The given array is empty");
			return;
		}
		
		PrintWriter writer = new PrintWriter(outputFile);
		
		for (int row = 0; row < data.length; row++) // If row isn't empty.
		{
			if (data[row] != null)
			{
				for (int col = 0; col < data[row].length; col++)
				{
					writer.print(data[row][col] + " ");
				}
				
				writer.print("\n");
			}
		}
		
		writer.close();
	}
	
	/**
	 * Returns the total of all the elements of the two dimensional array.
	 * 
	 * @param data A two dimensional array containing sales data.
	 * 
	 * @return The total sales made in the district.
	 * */
	public static double getTotal(double[][] data)
	{
		double total = 0.0;
		
		if (data == null)
		{
			return total;
		}
		
		for (int row = 0; row < data.length; row++) 
		{
			// If row isn't empty.
			if (data[row] != null)
			{
				for (int col = 0; col < data[row].length; col++)
				{
					total += data[row][col];
				}
			}
		}
		
		return total;
	}
	
	/**
	 * Returns the average of all the elements in a two dimensional array.
	 * 
	 * @param data A two dimensional array containing sales data.
	 * 
	 * @return The average sale of any category of all the stores under a district.
	 * */
	public static double getAverage(double[][] data)
	{
		if (data == null)
		{
			return 0.0;
		}
		
		int elements = 0;
		double total = 0.0;
		
		for (int row = 0; row < data.length; row++)
		{
			 // If row isn't empty.
			if (data[row] != null)
			{
				for (int col = 0; col < data[row].length; col++)
				{
					total += data[row][col];
					elements++;
				}
			}
		}
		
		double average = total/elements;
		
		return elements > 0 ? average : 0.0;
	}
	
	/**
	 * Returns the total of the selected row in the two dimensional array.
	 * 
	 * <p>Index 0 refers to the first row.</p>
	 * 
	 * @param data A two dimensional array containing sales data.
	 * @param row The row index to take the total of (0 refers to the first row).
	 * 
	 * @return Sum of the sales of the given row.
	 * */
	public static double getRowTotal(double[][] data, int row)
	{
		double total = 0.0;
			         
		if 
		(
			data == null 		//Data is empty.
		||  row < 0 			//Row cannot be negative.
		||  row > data.length 	//Out of bounds. 
		||  data[row] == null 	//Row is empty. 
		
		) return total;
		
		for (int col = 0; col < data[row].length; col++) 
		{
			total += data[row][col];
		}
		
		return total;
	}
	
	/**
	 * Returns the total of the selected column in the two dimensional array.
	 * 
	 * <p>
	 * Index 0 refers to the first column. 
	 * If a row in the two dimensional array doesn't have this column index,
	 * it is not an error. It doesn't participate in this method.
	 * </p>
	 * 
	 * @param data A two dimensional array containing sales data.
	 * @param row The column index to take the total of (0 refers to the first column).
	 * 
	 * @return Sum of the sales of the given column.
	 * */
	public static double getColumnTotal(double[][] data, int col)
	{
		if (data == null) // Given array is empty.
		{
			return 0.0;
		}
		
		double columnTotal = 0.0;
		
		for (int row = 0; row < data.length; row++)
		{	
			if (data[row] == null) // Checks if a row is empty.
			{
				columnTotal += 0.0;
			}
			else if (col < data[row].length) // If the given column is within bounds.
			{
				columnTotal += data[row][col];
			}
		}
		
		return columnTotal;
	}
	
	/**
	 * Returns the largest element of the selected row in the two dimensional array. 
	 * 
	 * <p>Index 0 refers to the first row.</p>
	 * 
	 * @param data A two dimensional array.
	 * @param row The row index to find the largest element of.
	 * 
	 * @return The largest element of the given row.
	 * */
	public static double getHighestInRow(double[][] data, int row)
	{
		// Conditions for when the given array or row is not workable.
		if 
		(
			data == null 			// Given array is empty. 
		||  row < 0		 			// Row is negative.
		||  row >= data.length		// Row is out of bounds.
		||  data[row] == null		// Row is empty.
		||  data[row].length == 0	// Row length is 0.
		
		) 	return -Double.MAX_VALUE;
		
		
		double highestValue = data[row][0];
		
		for (int col = 1; col < data[row].length; col++)
		{
			if (data[row][col] > highestValue)
			{
				highestValue = data[row][col];
			}
		}
		
		return highestValue;
	}
	
	/**
	 * Returns the index of the largest element of the selected row in the two dimensional array. 
	 * 
	 * <p>Index 0 refers to the first row.</p>
	 * 
	 * @param data A two dimensional array.
	 * @param row The row index to find the largest element of.
	 * 
	 * @return The index of the largest element of the given row.
	 * */
	
	public static int getHighestInRowIndex(double[][] data, int row)
	{
		// Conditions for when the given array or row is not workable.
		if 
		(
			data == null 			// Given array is empty. 
		||  row < 0		 			// Row is negative.
		||  row >= data.length		// Row is out of bounds.
		||  data[row] == null		// Row is empty.
		||  data[row].length == 0	// Row length is 0.
				
		) 	return -1; // Error.
				
		int highestIndex = -1;
		double highestValue = data[row][0];
				
		for (int col = 1; col < data[row].length; col++)
		{
			if (data[row][col] > highestValue)
			{
				highestValue = data[row][col];
				highestIndex = col;
			}
		}
				
		return highestIndex;
	}
	
	/**
	 * Returns the smallest element of the selected row in the two dimensional array. 
	 * 
	 * <p>Index 0 refers to the first row.</p>
	 * 
	 * @param data A two dimensional array.
	 * @param row The row index to find the smallest element of.
	 * 
	 * @return The smallest element of the given row.
	 * */
	public static double getLowestInRow(double[][] data, int row)
	{
		// Conditions for when the given array or row is not workable.
		if 
		(
			data == null 			// Given array is empty. 
		||  row < 0		 			// Row is negative.
		||  row >= data.length		// Row is out of bounds.
		||  data[row] == null		// Row is empty.
		||  data[row].length == 0	// Row length is 0.
		
		) 	return Double.MAX_VALUE; 
		// Returns the biggest value because there is no lowest value in the array.
		
		double lowestValue = data[row][0];
		
		for (int col = 1; col < data[row].length; col++)
		{
			if (data[row][col] < lowestValue)
			{
				lowestValue = data[row][col];
			}
		}
		
		return lowestValue;
	}
	
	/**
	 * Returns the index of the largest element of the selected row in the two dimensional array. 
	 * 
	 * <p>Index 0 refers to the first row.</p>
	 * 
	 * @param data A two dimensional array.
	 * @param row The row index to find the largest element of.
	 * 
	 * @return The index of the largest element of the given row.
	 * */
	
	public static int getLowestInRowIndex(double[][] data, int row)
	{
		// Conditions for when the given array or row is not workable.
		if 
		(
			data == null 			// Given array is empty. 
		||  row < 0		 			// Row is negative.
		||  row >= data.length		// Row is out of bounds.
		||  data[row] == null		// Row is empty.
		||  data[row].length == 0	// Row length is 0.
				
		) 	return -1; // Error.
				
		int lowestIndex = -1;
		double lowestValue = Double.MAX_VALUE;
				
		for (int col = 0; col < data[row].length; col++)
		{
			if (data[row][col] < lowestValue)
			{
				lowestValue = data[row][col];
				lowestIndex = col;
			}
		}
				
		return lowestIndex;
	}
	
	/**
	 * Returns the largest element of the selected column in the two dimensional array.
	 * 
	 * <p>
	 * Index 0 refers to the first column. If a row in the two dimensional array 
	 * doesn't have this column index, it is not an error, it doesn't participate in this method.
	 * </p>
	 * 
	 * @param data A two dimensional array.
	 * @param col The column index to find the largest element.
	 * 
	 * @return The largest element from the given column.
	 * */
	public static double getHighestInColumn(double[][] data, int col)
	{
		// Checks if data is empty.
		if (data == null || col < 0)
		{
			return -Double.MAX_VALUE;
		}

		double highestValue = -Double.MAX_VALUE;

		for (int row = 0; row < data.length; row++)
		{
			// Checks if row isn't empty and if column is in bounds.
			if (data[row] != null && col < data[row].length)
			{
				if (data[row][col] > highestValue)
				{
					highestValue = data[row][col];
				}
			}
		}
		
		return highestValue;
	}

	/**
	 * Returns the largest element's index of the selected column in the two dimensional array.
	 * 
	 * <p>
	 * Index 0 refers to the first column. If a row in the two dimensional array 
	 * doesn't have this column index, it is not an error, it doesn't participate in this method.
	 * </p>
	 * 
	 * @param data A two dimensional array.
	 * @param col The column index to find the largest element's index.
	 * 
	 * @return The largest element's index from the given column.
	 * */
	public static int getHighestInColumnIndex(double[][] data, int col)
	{
		// Checks if data is empty.
		if (data == null || col < 0)
		{
			return -1;
		}

		int highestIndex = -1;
		double highestValue = -Double.MAX_VALUE;

		for (int row = 0; row < data.length; row++)
		{
			// Checks if row isn't empty and if column is in bounds.
			if (data[row] != null && col < data[row].length)
			{
				if (data[row][col] > highestValue)
				{
					highestValue = data[row][col];
					highestIndex = row;
				}
			}
		}
		
		return highestIndex;
	}

	/**
	 * Returns the smallest element of the selected column in the two dimensional array.
	 * 
	 * <p>
	 * Index 0 refers to the first column. If a row in the two dimensional array 
	 * doesn't have this column index, it is not an error, it doesn't participate in this method.
	 * </p>
	 * 
	 * @param data A two dimensional array.
	 * @param col The column index to find the largest element.
	 * 
	 * @return The smallest element from the given column.
	 * */
	public static double getLowestInColumn(double[][] data, int col)
	{
		// Checks if data is empty.
		if (data == null || col < 0)
		{
			return Double.MAX_VALUE;
		}

		// Returns the biggest value because there is no lowest value in the array.
		double lowestValue = Double.MAX_VALUE;

		for (int row = 0; row < data.length; row++)
		{
			// Checks if row isn't empty and if column is in bounds.
			if (data[row] != null && col < data[row].length)
			{
				if (data[row][col] < lowestValue)
				{
					lowestValue = data[row][col];
				}
			}
		}
		
		return lowestValue;
	}

	/**
	 * Returns the smallest element's index of the selected column in the two dimensional array.
	 * 
	 * <p>
	 * Index 0 refers to the first column. If a row in the two dimensional array 
	 * doesn't have this column index, it is not an error, it doesn't participate in this method.
	 * </p>
	 * 
	 * @param data A two dimensional array.
	 * @param col The column index to find the smallest element's index.
	 * 
	 * @return The smallest element's index from the given column.
	 * */
	public static int getLowestInColumnIndex(double[][] data, int col)
	{
		// Checks if data is empty.
		if (data == null || col < 0)
		{
			return -1;
		}

		int lowestIndex = -1;
		double lowestValue = Double.MAX_VALUE;

		for (int row = 0; row < data.length; row++)
		{
			// Checks if row isn't empty and if column is in bounds.
			if (data[row] != null && col < data[row].length)
			{
				if (data[row][col] < lowestValue)
				{
					lowestValue = data[row][col];
					lowestIndex = row;
				}
			}
		}
		
		return lowestIndex;
	}

	/**
	 * Returns the largest element in the two dimensional array.
	 * 
	 * @param data The two dimensional array.
	 * 
	 * @return the largest element in the two dimensional array.
	 * */
	public static double getHighestInArray(double[][] data)
	{
		if (data == null) // The array is empty.
		{
			return 0.0;
		}
		
		double highestInArray = getHighestInRow(data, 0);
		
		for (int row = 1; row < data.length; row++)
		{
			double highestInRow = getHighestInRow(data, row);
			
			if (highestInRow > highestInArray)
			{
				highestInArray = highestInRow;
			}
		}
		
		// The array failed all the conditions in getHighestInRow().
		if (highestInArray == -Double.MAX_VALUE)
		{
			return 0.0;
		}
		
		return highestInArray;
	}

	/**
	 * Returns the smallest element in the two dimensional array.
	 * 
	 * @param data The two dimensional array.
	 * 
	 * @return the smallest element in the two dimensional array.
	 * */
	public static double getLowestInArray(double[][] data)
	{
		if (data == null) // The array is empty.
		{
			return 0.0;
		}
		
		double lowestInArray = getLowestInRow(data, 0);
		
		for (int row = 1; row < data.length; row++)
		{
			double lowestInRow = getLowestInRow(data, row);
			
			if (lowestInRow < lowestInArray)
			{
				lowestInArray = lowestInRow;
			}
		}
		
		// The array failed all the conditions in getLowestInRow().
		if (lowestInArray == Double.MAX_VALUE)
		{
			return 0.0;
		}
		
		return lowestInArray;
	}

}
