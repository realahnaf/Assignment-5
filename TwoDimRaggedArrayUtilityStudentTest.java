/*
 * Class: CMSC203 
 * Instructor: Grigoriy Grinberg
 * Description: This class represents Student test cases for a TwoDimRaggedArrayUtility object.
 * Due: 11/17/2025
 * Platform/compiler: Windows
 * I pledge that I have completed the programming assignment independently.
 *  I have not copied the code from a student or any source. 
 *  I have not given my code to any student.
 *  Print your Name here: Ahnaf Ahmed
 */

import java.io.*;
import static org.junit.Assert.*;
import org.junit.jupiter.api.Assertions;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * This class represents Student test cases for a TwoDimRaggedArrayUtility object.
 * 
 * @author Ahnaf Ahmed
 * @version 11/15/2025
 * 
 */
public class TwoDimRaggedArrayUtilityStudentTest {
	
	private double[][] dataSet1 = {
		{ 1, 2, 3 },
		{ 4, 5 },
		{ 6, 7, 8, 9 }
	};
	
	private double[][] district3 = {
		{ 1.65, 4.50, 2.36, 7.45, 3.44, 6.23 },
		{ 2.22, -3.24, -1.66, -5.48, 3.46 },
		{ 4.23, 2.29, 5.29 },
		{ 2.76, 3.76, 4.29, 5.48, 3.43 },
		{ 3.38, 3.65, 3.76 },
		{ 2.46, 3.34, 2.38, 8.26, 5.34 }
	};
	
	private double[][] district4 = {
		{ 1253.65, 4.50, 2154.36, 7532.45, 3388.44 },
		{ 2876.22, -3.24, 1954.66 },
		{ 4896.23, 2.29, 5499.29 },
		{ 2256.76, 3.76, 4286.29, 5438.48, 3794.43 },
		{ 3184.38, 3654.65, 3455.76, 6387.23, 4265.77, 4592.45 },
		{ 2657.46, 3265.34, 2256.38, 8935.26, 5287.34, 6598.23 }
	};  
	
	private double[][] district5 = {
		{ 12536.54, 45665.05, 21543.66, 75324.57, 33884.48, 65982.39 },
		{ 28762.21, 35762.42, 19546.63 },
		{ 48962.34, 28552.95, 23863.66, 54992.97 },
		{ 22567.63, 36237.64, 42862.95, 54384.86, 37944.37 },
		{ 31843.86, 36546.57, 34557.68, 63872.39, 42657.70, 45924.51 },
		{ 26574.65, 32653.46, 22563.87, 89352.68, 52873.49 }
	};
	
	public double[][] nullArray = null;
	
	private double[][] dataSet5 = new double[4][];
	
	@Before
	public void setUp() throws Exception {
		dataSet5[0] = new double[3];
//		dataSet5[1] = new double[2];
		dataSet5[2] = new double[4];
		dataSet5[3] = new double[2];
		
		dataSet5[0] = new double[]{ -2.5, -5.3, 6.1 };
		dataSet5[2] = new double[]{ -4.2, 7.3, -5.9, 2.6 };
		dataSet5[3] = new double[]{ -4.4, 8.2 };
	}

	@After
	public void tearDown() throws Exception {
		dataSet5 = null;
	}

	// Reads data from a file correctly and correctly stores it in an array.
	@Test
	public void testReadFile() throws FileNotFoundException
	{
		File file1 = new File("src/data/district3.txt");
		File file2 = new File("src/data/district4.txt");
		File file3 = new File("src/data/district5.txt");
		Assertions.assertArrayEquals(district3, TwoDimRaggedArrayUtility.readFile(file1));
		Assertions.assertArrayEquals(district4, TwoDimRaggedArrayUtility.readFile(file2));
		Assertions.assertArrayEquals(district5, TwoDimRaggedArrayUtility.readFile(file3));
	}
	
	// Writes data from an array into a file.
	// Test uses readFile() to verify if a file was written correctly.
	@Test
	public void testWriteToFile() throws FileNotFoundException
	{
		File outputFile1 = new File("src/testWriter/district3copy.txt");
		File outputFile2 = new File("src/testWriter/district4copy.txt");
		File outputFile3 = new File("src/testWriter/district5copy.txt");
		
		TwoDimRaggedArrayUtility.writeToFile(district3, outputFile1);
		TwoDimRaggedArrayUtility.writeToFile(district4, outputFile2);
		TwoDimRaggedArrayUtility.writeToFile(district5, outputFile3);
		
		Assertions.assertArrayEquals(district3, TwoDimRaggedArrayUtility.readFile(outputFile1));
		Assertions.assertArrayEquals(district4, TwoDimRaggedArrayUtility.readFile(outputFile2));
		Assertions.assertArrayEquals(district5, TwoDimRaggedArrayUtility.readFile(outputFile3));
	}
	
	// Also covers null array and null row.
	@Test
	public void testGetTotal()
	{
		assertEquals(45.0, TwoDimRaggedArrayUtility.getTotal(dataSet1), .001);
		assertEquals(85.03, TwoDimRaggedArrayUtility.getTotal(district3), .001);
		assertEquals(0.0, TwoDimRaggedArrayUtility.getTotal(nullArray), .001);
		assertEquals(1.9, TwoDimRaggedArrayUtility.getTotal(dataSet5), .001);
	}
	
	// Also covers null array and null row.
	@Test 
	public void testGetAverage()
	{
		assertEquals(5.0, TwoDimRaggedArrayUtility.getAverage(dataSet1), .001);
		assertEquals(3.149, TwoDimRaggedArrayUtility.getAverage(district3), .001);
		assertEquals(0.0, TwoDimRaggedArrayUtility.getAverage(nullArray), .001);
		assertEquals(0.211, TwoDimRaggedArrayUtility.getAverage(dataSet5), .001);
	}
	
	/**
	 * Test getRowTotal method
	 * Returns the total of all the elements of row 1.
	 * Row 0 refers to the first row in the two dimensional array
	 */
	@Test
	public void testGetRowTotal() {
		assertEquals(9.0,TwoDimRaggedArrayUtility.getRowTotal(dataSet1,1),.001);
		assertEquals(-4.7,TwoDimRaggedArrayUtility.getRowTotal(district3,1),.001);
	}
	
	
	// Checks for out of bounds columns and null rows.
	@Test
	public void testGetColumnTotal()
	{
		assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(dataSet1, 0), .001);
		assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(dataSet1, 2), .001);
		assertEquals(9.0, TwoDimRaggedArrayUtility.getColumnTotal(dataSet1, 3), .001);
		assertEquals(15.71, TwoDimRaggedArrayUtility.getColumnTotal(district3, 3), .001);
		assertEquals(16735.98, TwoDimRaggedArrayUtility.getColumnTotal(district4, 4), .001);
		assertNotEquals(-11.1, TwoDimRaggedArrayUtility.getColumnTotal(dataSet5, 4), .001);
		assertEquals(-11.1, TwoDimRaggedArrayUtility.getColumnTotal(dataSet5, 0), .001);
	}
	
	@Test
	public void testGetHighestInRow()
	{
		assertEquals(3.0, TwoDimRaggedArrayUtility.getHighestInRow(dataSet1, 0), .001);
		assertEquals(3.46, TwoDimRaggedArrayUtility.getHighestInRow(district3, 1), .001);
		assertEquals(8935.26, TwoDimRaggedArrayUtility.getHighestInRow(district4, 5), .001);
		assertNotEquals(23863.66, TwoDimRaggedArrayUtility.getHighestInRow(district5, 2), .001);
	}
	
	@Test
	public void testGetHighestInRowIndex()
	{
		assertEquals(2, TwoDimRaggedArrayUtility.getHighestInRowIndex(dataSet1, 0));
		assertEquals(4, TwoDimRaggedArrayUtility.getHighestInRowIndex(district3, 1));
		assertEquals(3, TwoDimRaggedArrayUtility.getHighestInRowIndex(district4, 5));
		assertEquals(3, TwoDimRaggedArrayUtility.getHighestInRowIndex(district5, 2));
	}
	
	@Test
	public void testGetLowestInRow()
	{
		assertEquals(4.0, TwoDimRaggedArrayUtility.getLowestInRow(dataSet1, 1), .001);
		assertEquals(-5.48, TwoDimRaggedArrayUtility.getLowestInRow(district3, 1), .001);
		assertEquals(2256.38, TwoDimRaggedArrayUtility.getLowestInRow(district4, 5), .001);
		assertEquals(31843.86, TwoDimRaggedArrayUtility.getLowestInRow(district5, 4), .001);
	}

	@Test
	public void testGetLowestInRowIndex()
	{
		assertEquals(0, TwoDimRaggedArrayUtility.getLowestInRowIndex(dataSet1, 1));
		assertEquals(3, TwoDimRaggedArrayUtility.getLowestInRowIndex(district3, 1));
		assertEquals(2, TwoDimRaggedArrayUtility.getLowestInRowIndex(district4, 5));
		assertEquals(0, TwoDimRaggedArrayUtility.getLowestInRowIndex(district5, 4));
	}

	// Checks for out of bounds columns and null rows.
	@Test
	public void testGetHighestInColumn()
	{
		assertEquals(6, TwoDimRaggedArrayUtility.getHighestInColumn(dataSet1, 0), .001);
		assertEquals(6598.23, TwoDimRaggedArrayUtility.getHighestInColumn(district4, 5), .001);
		assertNotEquals(6598.23, TwoDimRaggedArrayUtility.getHighestInColumn(district4, -6), .001);
		assertNotEquals(6598.23, TwoDimRaggedArrayUtility.getHighestInColumn(district5, 6), .001); // Out of bound.
		assertEquals(52873.49, TwoDimRaggedArrayUtility.getHighestInColumn(district5, 4), .001);
	}
	
	@Test
	public void testGetHighestInColumnIndex()
	{
		assertEquals(2, TwoDimRaggedArrayUtility.getHighestInColumnIndex(dataSet1, 0));
		assertEquals(5, TwoDimRaggedArrayUtility.getHighestInColumnIndex(district4, 5));
		assertEquals(5, TwoDimRaggedArrayUtility.getHighestInColumnIndex(district5, 4));
		assertEquals(-1, TwoDimRaggedArrayUtility.getHighestInColumnIndex(district5, 6)); // Out of bounds.
	}
	
	@Test
	public void testGetLowestInColumn()
	{
		assertEquals(1, TwoDimRaggedArrayUtility.getLowestInColumn(dataSet1, 0), .001);
		assertEquals(3.43, TwoDimRaggedArrayUtility.getLowestInColumn(district3, 4), .001);
		// Out of bounds.
		assertEquals(Double.MAX_VALUE, TwoDimRaggedArrayUtility.getLowestInColumn(district4, 7), .001);
		assertEquals(33884.48, TwoDimRaggedArrayUtility.getLowestInColumn(district5, 4), .001);
	}
	
	@Test
	public void testGetLowestInColumnIndex()
	{
		assertEquals(0, TwoDimRaggedArrayUtility.getLowestInColumnIndex(dataSet1, 0));
		assertEquals(3 , TwoDimRaggedArrayUtility.getLowestInColumnIndex(district3, 4));
		assertEquals(-1, TwoDimRaggedArrayUtility.getLowestInColumnIndex(district4, 7));
		assertEquals(0, TwoDimRaggedArrayUtility.getLowestInColumnIndex(district5, 4));
		assertEquals(3, TwoDimRaggedArrayUtility.getLowestInColumnIndex(dataSet5, 0)); // Missing row index 1.
	}

	@Test
	public void getHighestInArray()
	{
		assertEquals(9.0, TwoDimRaggedArrayUtility.getHighestInArray(dataSet1), .001);
		assertEquals(8.26, TwoDimRaggedArrayUtility.getHighestInArray(district3), .001);
		assertEquals(8935.26, TwoDimRaggedArrayUtility.getHighestInArray(district4), .001);
		assertEquals(89352.68, TwoDimRaggedArrayUtility.getHighestInArray(district5), .001);
		assertEquals(8.2, TwoDimRaggedArrayUtility.getHighestInArray(dataSet5), .001);
		assertEquals(0.0, TwoDimRaggedArrayUtility.getHighestInArray(nullArray), .001);
	}
	
	@Test
	public void getLowestInArray()
	{
		assertEquals(1, TwoDimRaggedArrayUtility.getLowestInArray(dataSet1), .001);
		assertEquals(-5.9, TwoDimRaggedArrayUtility.getLowestInArray(dataSet5), .001);
		assertEquals(-5.48, TwoDimRaggedArrayUtility.getLowestInArray(district3), .001);
		assertEquals(-3.24, TwoDimRaggedArrayUtility.getLowestInArray(district4), .001);
		assertEquals(12536.54, TwoDimRaggedArrayUtility.getLowestInArray(district5), .001);
		assertEquals(0.0, TwoDimRaggedArrayUtility.getLowestInArray(nullArray), .001);
	}





}
