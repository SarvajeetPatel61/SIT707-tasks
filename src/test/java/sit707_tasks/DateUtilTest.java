package sit707_tasks;

import java.util.Random;
import org.junit.Assert;
import org.junit.Test;

/**
 * Unit tests for DateUtil class - Boundary Value Testing
 *
 * @author Sarvajeet Patel
 * @student_id 224888873
 * @email s224888873@deakin.edu.au
 */
public class DateUtilTest {

	// =====================================================================
	// Student Identity Tests
	// =====================================================================

	@Test
	public void testStudentIdentity() {
		String studentId = "224888873";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Sarvajeet Patel";
		Assert.assertNotNull("Student name is null", studentName);
	}

	// =====================================================================
	// January 2024 - Provided Sample Tests
	// =====================================================================

	@Test
	public void testMaxJanuary31ShouldIncrementToFebruary1() {
		// January max boundary area: max+1
		DateUtil date = new DateUtil(31, 1, 2024);
		System.out.println("january31ShouldIncrementToFebruary1 > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(1, date.getDay());
	}

	@Test
	public void testMaxJanuary31ShouldDecrementToJanuary30() {
		// January max boundary area: max-1
		DateUtil date = new DateUtil(31, 1, 2024);
		System.out.println("january31ShouldDecrementToJanuary30 > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(1, date.getMonth());
	}

	@Test
	public void testNominalJanuary() {
		int rand_day_1_to_31 = 1 + new Random().nextInt(31);
		DateUtil date = new DateUtil(rand_day_1_to_31, 1, 2024);
		System.out.println("testJanuaryNominal > " + date);
		date.increment();
		System.out.println(date);
	}

	// =====================================================================
	// January 2024 - Minimum Boundary (Completed)
	// =====================================================================

	@Test
	public void testMinJanuary1ShouldIncrementToJanuary2() {
		// January min boundary area: min+1
		DateUtil date = new DateUtil(1, 1, 2024);
		System.out.println("testMinJanuary1ShouldIncrementToJanuary2 > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(2, date.getDay());
		Assert.assertEquals(1, date.getMonth());
	}

	@Test
	public void testMinJanuary1ShouldDecrementToDecember31() {
		// January min boundary area: min-1 (crosses into previous year)
		DateUtil date = new DateUtil(1, 1, 2024);
		System.out.println("testMinJanuary1ShouldDecrementToDecember31 > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(12, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	// =====================================================================
	// TABLE A - Previous Date Tests (Decrement)
	// =====================================================================

	// --- Day boundary tests (Month=June, Year=1994) ---

	@Test
	public void test1A_June1ShouldDecrementToMay31() {
		// 1A: day=1, month=6, year=1994 -> previous = 31-5-1994
		DateUtil date = new DateUtil(1, 6, 1994);
		System.out.println("1A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(5, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test2A_June2ShouldDecrementToJune1() {
		// 2A: day=2, month=6, year=1994 -> previous = 1-6-1994
		DateUtil date = new DateUtil(2, 6, 1994);
		System.out.println("2A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test3A_June15ShouldDecrementToJune14() {
		// 3A: day=15, month=6, year=1994 -> previous = 14-6-1994
		DateUtil date = new DateUtil(15, 6, 1994);
		System.out.println("3A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test4A_June30ShouldDecrementToJune29() {
		// 4A: day=30, month=6, year=1994 -> previous = 29-6-1994
		DateUtil date = new DateUtil(30, 6, 1994);
		System.out.println("4A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test(expected = RuntimeException.class)
	public void test5A_June31IsInvalidDate() {
		// 5A: day=31, month=6, year=1994 -> Invalid Date (June has only 30 days)
		System.out.println("5A > June 31 1994 is invalid - expect RuntimeException");
		DateUtil date = new DateUtil(31, 6, 1994);
	}

	// --- Month boundary tests (Day=15, Year=1994) ---

	@Test
	public void test6A_January15ShouldDecrementToJanuary14() {
		// 6A: day=15, month=1, year=1994 -> previous = 14-1-1994
		DateUtil date = new DateUtil(15, 1, 1994);
		System.out.println("6A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test7A_February15ShouldDecrementToFebruary14() {
		// 7A: day=15, month=2, year=1994 -> previous = 14-2-1994
		DateUtil date = new DateUtil(15, 2, 1994);
		System.out.println("7A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test8A_November15ShouldDecrementToNovember14() {
		// 8A: day=15, month=11, year=1994 -> previous = 14-11-1994
		DateUtil date = new DateUtil(15, 11, 1994);
		System.out.println("8A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(11, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test9A_December15ShouldDecrementToDecember14() {
		// 9A: day=15, month=12, year=1994 -> previous = 14-12-1994
		DateUtil date = new DateUtil(15, 12, 1994);
		System.out.println("9A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(12, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	// --- Year boundary tests (Day=15, Month=June) ---

	@Test
	public void test10A_Year1700June15ShouldDecrementToJune14() {
		// 10A: day=15, month=6, year=1700 -> previous = 14-6-1700
		DateUtil date = new DateUtil(15, 6, 1700);
		System.out.println("10A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(1700, date.getYear());
	}

	@Test
	public void test11A_Year1701June15ShouldDecrementToJune14() {
		// 11A: day=15, month=6, year=1701 -> previous = 14-6-1701
		DateUtil date = new DateUtil(15, 6, 1701);
		System.out.println("11A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(1701, date.getYear());
	}

	@Test
	public void test12A_Year2023June15ShouldDecrementToJune14() {
		// 12A: day=15, month=6, year=2023 -> previous = 14-6-2023
		DateUtil date = new DateUtil(15, 6, 2023);
		System.out.println("12A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	@Test
	public void test13A_Year2024June15ShouldDecrementToJune14() {
		// 13A: day=15, month=6, year=2024 -> previous = 14-6-2024
		DateUtil date = new DateUtil(15, 6, 2024);
		System.out.println("13A > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	// =====================================================================
	// TABLE B - Next Date Tests (Increment)
	// =====================================================================

	// --- Day boundary tests (Month=June, Year=1994) ---

	@Test
	public void test1B_June1ShouldIncrementToJune2() {
		// 1B: day=1, month=6, year=1994 -> next = 2-6-1994
		DateUtil date = new DateUtil(1, 6, 1994);
		System.out.println("1B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(2, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test2B_June2ShouldIncrementToJune3() {
		// 2B: day=2, month=6, year=1994 -> next = 3-6-1994
		DateUtil date = new DateUtil(2, 6, 1994);
		System.out.println("2B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(3, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test3B_June15ShouldIncrementToJune16() {
		// 3B: day=15, month=6, year=1994 -> next = 16-6-1994
		DateUtil date = new DateUtil(15, 6, 1994);
		System.out.println("3B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test4B_June30ShouldIncrementToJuly1() {
		// 4B: day=30, month=6, year=1994 -> next = 1-7-1994 (June has 30 days)
		DateUtil date = new DateUtil(30, 6, 1994);
		System.out.println("4B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(7, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test(expected = RuntimeException.class)
	public void test5B_June31IsInvalidDate() {
		// 5B: day=31, month=6, year=1994 -> Invalid Date (June has only 30 days)
		System.out.println("5B > June 31 1994 is invalid - expect RuntimeException");
		DateUtil date = new DateUtil(31, 6, 1994);
	}

	// --- Month boundary tests (Day=15, Year=1994) ---

	@Test
	public void test6B_January15ShouldIncrementToJanuary16() {
		// 6B: day=15, month=1, year=1994 -> next = 16-1-1994
		DateUtil date = new DateUtil(15, 1, 1994);
		System.out.println("6B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test7B_February15ShouldIncrementToFebruary16() {
		// 7B: day=15, month=2, year=1994 -> next = 16-2-1994
		DateUtil date = new DateUtil(15, 2, 1994);
		System.out.println("7B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test8B_November15ShouldIncrementToNovember16() {
		// 8B: day=15, month=11, year=1994 -> next = 16-11-1994
		DateUtil date = new DateUtil(15, 11, 1994);
		System.out.println("8B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(11, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test
	public void test9B_December15ShouldIncrementToDecember16() {
		// 9B: day=15, month=12, year=1994 -> next = 16-12-1994
		DateUtil date = new DateUtil(15, 12, 1994);
		System.out.println("9B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(12, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	// --- Year boundary tests (Day=15, Month=June) ---

	@Test
	public void test10B_Year1700June15ShouldIncrementToJune16() {
		// 10B: day=15, month=6, year=1700 -> next = 16-6-1700
		DateUtil date = new DateUtil(15, 6, 1700);
		System.out.println("10B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(1700, date.getYear());
	}

	@Test
	public void test11B_Year1701June15ShouldIncrementToJune16() {
		// 11B: day=15, month=6, year=1701 -> next = 16-6-1701
		DateUtil date = new DateUtil(15, 6, 1701);
		System.out.println("11B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(1701, date.getYear());
	}

	@Test
	public void test12B_Year2023June15ShouldIncrementToJune16() {
		// 12B: day=15, month=6, year=2023 -> next = 16-6-2023
		DateUtil date = new DateUtil(15, 6, 2023);
		System.out.println("12B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	@Test
	public void test13B_Year2024June15ShouldIncrementToJune16() {
		// 13B: day=15, month=6, year=2024 -> next = 16-6-2024
		DateUtil date = new DateUtil(15, 6, 2024);
		System.out.println("13B > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	// =====================================================================
	// EXTRA - February Leap Year Tests
	// =====================================================================

	@Test
	public void testFebruary28LeapYearShouldIncrementToFebruary29() {
		// Leap year 2000: Feb 28 -> Feb 29
		DateUtil date = new DateUtil(28, 2, 2000);
		System.out.println("Feb LeapYear > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2000, date.getYear());
	}

	@Test
	public void testFebruary29LeapYearShouldIncrementToMarch1() {
		// Leap year 2000: Feb 29 -> Mar 1
		DateUtil date = new DateUtil(29, 2, 2000);
		System.out.println("Feb LeapYear last day > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(3, date.getMonth());
		Assert.assertEquals(2000, date.getYear());
	}

	@Test
	public void testFebruary28NonLeapYearShouldIncrementToMarch1() {
		// Non-leap year 1994: Feb 28 -> Mar 1
		DateUtil date = new DateUtil(28, 2, 1994);
		System.out.println("Feb NonLeapYear last day > " + date);
		date.increment();
		System.out.println(date);
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(3, date.getMonth());
		Assert.assertEquals(1994, date.getYear());
	}

	@Test(expected = RuntimeException.class)
	public void testFebruary29NonLeapYearIsInvalid() {
		// Non-leap year 1994: Feb 29 does not exist -> RuntimeException
		System.out.println("Feb 29 NonLeapYear 1994 is invalid - expect RuntimeException");
		DateUtil date = new DateUtil(29, 2, 1994);
	}

	@Test
	public void testFebruary29LeapYearShouldDecrementToFebruary28() {
		// Leap year 2000: Feb 29 -> previous = Feb 28
		DateUtil date = new DateUtil(29, 2, 2000);
		System.out.println("Feb 29 LeapYear decrement > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(28, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2000, date.getYear());
	}

	@Test
	public void testFebruary1LeapYearShouldDecrementToJanuary31() {
		// Leap year 2000: Feb 1 -> previous = Jan 31
		DateUtil date = new DateUtil(1, 2, 2000);
		System.out.println("Feb 1 LeapYear decrement > " + date);
		date.decrement();
		System.out.println(date);
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2000, date.getYear());
	}
}
