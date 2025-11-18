/*
 * Class: CMSC203 
 * Instructor: Grigoriy Grinberg
 * Description: This class represents Student test cases for a HolidayBonus object.
 * Due: 11/17/2025
 * Platform/compiler: Windows
 * I pledge that I have completed the programming assignment independently.
 *  I have not copied the code from a student or any source. 
 *  I have not given my code to any student.
 *  Print your Name here: Ahnaf Ahmed
 */

import static org.junit.Assert.*;
import java.io.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;

/**
 * This class represents Student test cases for a HolidayBonus object.
 * 
 * @author Ahnaf Ahmed
 * @version 11/15/2025
 * 
 */
public class HolidayBonusTestStudent {

	private double[][] dataSet1 = {  // Bonus:
			{ 1, 2, 3 },				// +3000
			{ 4, 5 }, 				// +4000
			{ 6, 7, 8 } 				// +15000
		  };							// 22,000
	
	private double[][] dataSet2 = { 	// Bonus:
			{ 7, 2, 9, 4 }, 			// +14000
			{ 5 }, 					// +1000
			{ 8, 1, 3 }, 			// +4000
			{ 11, 6, 7, 2 } 			// +13000
		  };							// 32,000
	
	private double[][] dataSet3 = { 		// Bonus:
			{ 7.2, 2.5, 9.3, 4.8 }, 		// +14000
			{ 5.9 },						// +1000
			{ 8.1, 1.7, 3.3 },			// +4000
			{ 11.6, 6.9, 7.3, 2.7 } 		// +13000
		  };								// 32,000
	
	private double[][] dataSet4 = {		// Bonus:
			{ -2.5, -5.3, 6.1 },  		// +5000
			{ -4.4, 8.2 },		 		// +5000
			{ 2.3, -7.5 },				// +5000
			{ -4.2, 7.3, -5.9, 2.6 } 	// +7000
		  };								// 22,000
	
	private double[][] dataSet5 = new double[4][];
	
	private double[][] dataSet6;
	
	@Before
	public void setUp() throws Exception {
		dataSet5[0] = new double[3];
//		dataSet5[1] = new double[2];
		dataSet5[2] = new double[4];
		dataSet5[3] = new double[2];
															// Bonus:
		dataSet5[0] = new double[]{ -2.5, -5.3, 6.1 };		// +5000
		dataSet5[2] = new double[]{ -4.2, 7.3, -5.9, 2.6 };	// +7000
		dataSet5[3] = new double[]{ -4.4, 8.2 };				// +5000
	}														// 17000

	@After
	public void tearDown() throws Exception {
		dataSet5 = null;
	}

	// Data Set 1.
	
	@Test
	public void testCalculateHolidayBonusA() {
		try {
			File file = new File("src/data/dataSet1.txt");
			double[][] dataSet1 = TwoDimRaggedArrayUtility.readFile(file); 
			double[] result = HolidayBonus.calculateHolidayBonus(dataSet1);
			assertEquals(3000.0, result[0], .001);
			assertEquals(4000.0, result[1], .001);
			assertEquals(15000.0, result[2], .001);
		} catch (Exception e) {
			fail("This should not have caused an Exception");
		}

	}
	
	@Test
	public void testCalculateTotalHolidayBonusA() {
		assertEquals(22000.0, HolidayBonus.calculateTotalHolidayBonus(dataSet1), .001);
	}
	
	// Data Set 2.
	
	@Test
	public void testCalculateHolidayBonusB() {
		try {
			double[] result = HolidayBonus.calculateHolidayBonus(dataSet2);
			assertEquals(14000.0, result[0], .001);
			assertEquals(1000.0, result[1], .001);
			assertEquals(4000.0, result[2], .001);
			assertEquals(13000.0, result[3], .001);
		} catch (Exception e) {
			fail("This should not have caused an Exception");
		}

	}

	@Test
	public void testCalculateTotalHolidayBonusB() {
		assertEquals(32000.0, HolidayBonus.calculateTotalHolidayBonus(dataSet2), .001);
	}
	
	// Data Set 3.
	
	@Test
	public void testCalculateHolidayBonusC() {
		try {
			double[] result = HolidayBonus.calculateHolidayBonus(dataSet3);
			assertEquals(14000.0, result[0], .001);
			assertEquals(1000.0, result[1], .001);
			assertEquals(4000.0, result[2], .001);
			assertEquals(13000.0, result[3], .001);
		} catch (Exception e) {
			fail("This should not have caused an Exception");
		}

	}

	@Test
	public void testCalculateTotalHolidayBonusC() {
		assertEquals(32000.0, HolidayBonus.calculateTotalHolidayBonus(dataSet3), .001);
	}
	
	// Data Set 4.
	
	@Test
	public void testCalculateHolidayBonusD() {
		try {
			double[] result = HolidayBonus.calculateHolidayBonus(dataSet4);
			assertEquals(5000.0, result[0], .001);
			assertEquals(5000.0, result[1], .001);
			assertEquals(5000.0, result[2], .001);
			assertEquals(7000.0, result[3], .001);
		} catch (Exception e) {
			fail("This should not have caused an Exception");
		}

	}

	@Test
	public void testCalculateTotalHolidayBonusD() {
		assertEquals(22000.0, HolidayBonus.calculateTotalHolidayBonus(dataSet4), .001);
	}
	
	// Data Set 5, null row case.
	
	@Test
	public void testCalculateHolidayBonusE() {
		try {
			double[] result = HolidayBonus.calculateHolidayBonus(dataSet5);
			assertEquals(5000.0, result[0], .001);
			assertEquals(0.0, result[1], .001);
			assertEquals(7000.0, result[2], .001);
			assertEquals(5000.0, result[3], .001);
		} catch (Exception e) {
			fail("This should not have caused an Exception");
		}

	}

	@Test
	public void testCalculateTotalHolidayBonusE() {
		assertEquals(17000.0, HolidayBonus.calculateTotalHolidayBonus(dataSet5), .001);
	}
	
	// Data Set 5, null array case.
	
	@Test
	public void testCalculateHolidayBonusF() {
		try {
			double[] result = new double[0];
			Assertions.assertArrayEquals(result, HolidayBonus.calculateHolidayBonus(dataSet6),
					"The arrays should be equal.");
			
		} catch (Exception e) {
			fail("This should not have caused an Exception");
		}
		
		
	}

	@Test
	public void testCalculateTotalHolidayBonusF() {
		assertEquals(0.0, HolidayBonus.calculateTotalHolidayBonus(dataSet6), .001);
	}
}
