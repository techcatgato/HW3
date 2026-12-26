package il.ac.tau.cs.software1.collections;

import java.util.*;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (var map : mapsList) {
			for (var c : map.keySet()) {
				counts.putIfAbsent(c, new HashMap<>());
				for (var s : map.get(c)) {
					counts.get(c).put(s, counts.get(c).getOrDefault(s, 0) + 1);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (var c : counts.keySet()) {
			int mx = 0;
			for (int count: counts.get(c).values()) {

				if (count>mx) {
					mx = count;
				}
			}
			result.put(c, mx);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15

		Comparator<Integer> weirdSortComparator = (a, b) -> {

			if (Math.cos(a % p) < Math.cos(b % p)) {
				return -1;
			} else if (Math.cos(a % p) > Math.cos(b % p)) {
				return 1;
			} else {
				return 0;
			}
		};

		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, weirdSortComparator);

		return result;
	}
}
