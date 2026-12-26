package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character key : dict.keySet()) {
				counts.putIfAbsent(key, new HashMap<>());
				Map<String, Integer> innerMap = counts.get(key);
				for (String str : dict.get(key)) {
					innerMap.put(str, innerMap.getOrDefault(str, 0) + 1);
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character key : counts.keySet()) {
			int maxCount = 0;
			for (Integer count : counts.get(key).values()) {
				maxCount = Math.max(maxCount, count);
			}
			result.put(key, maxCount);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, (a, b) -> {
			double modA = Math.cos(a % p);
			double modB = Math.cos(b % p);
			return Double.compare(modA, modB);
		});
		return result;
	}
}
