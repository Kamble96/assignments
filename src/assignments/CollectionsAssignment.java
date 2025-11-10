package assignments;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CollectionsAssignment {

	public static void main(String[] args) {

		// Create Lists with area of top 5 largest cities. Print the total area of the
		// 3rd and 4th cities combined.
		List<Integer> largestCities = new ArrayList<Integer>();
		largestCities.add(500);
		largestCities.add(506);
		largestCities.add(878);
		largestCities.add(787);
		largestCities.add(989);
		System.out.println(largestCities.get(2) + largestCities.get(3));

		// Create a set of the top 10 most visited tourist attractions in the world and
		// print out all of them and its size.
		Set<String> famiousPlaces = new HashSet<String>();
		famiousPlaces.add("Agra");
		famiousPlaces.add("Tajmahal");
		famiousPlaces.add("IndiaGate");
		famiousPlaces.add("QuitubMinar");
		famiousPlaces.add("Parliament");
		famiousPlaces.add("Colgate");
		famiousPlaces.add("Sea");
		famiousPlaces.add("Goa");
		famiousPlaces.add("Dubai");
		famiousPlaces.add("Agra");
		System.out.println(famiousPlaces);
		System.out.println(famiousPlaces.size());

		// Create an array of 10 numbers (any 10 numbers) and print out the Average of
		// 5th and6th Value.

		int[] tenNumbers = { 1, 2, 3, 4, 5, 6, 7, 5, 6, 6 };
		System.out.println(tenNumbers[5] + tenNumbers[6]);

		// Create a list of the top 5 highest-grossing movies of all time and print out
		// the thirdmovie on the list.
		
		List<String> movies = new ArrayList<>();
		movies.add("Coolie");
		movies.add("KGF");
		movies.add("KGF2");
		movies.add("Salar");
		movies.add("Don");
		System.out.println(movies.get(3));

	}
}
