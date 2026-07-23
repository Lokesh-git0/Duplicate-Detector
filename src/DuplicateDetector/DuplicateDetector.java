package DuplicateDetector;

import java.util.*;


public class DuplicateDetector {

    // ---------- Approach 1: HashSet / HashMap (O(n) time) ----------

    public static boolean hasDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        for (int num : arr) {
            if (!seen.add(num)) { // add() returns false if already present
                return true;
            }
        }
        return false;
    }

    public static Set<Integer> findDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>(); // preserves first-seen order
        for (int num : arr) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        return duplicates;
    }

    public static Map<Integer, Integer> frequencyMap(int[] arr) {
        Map<Integer, Integer> freq = new LinkedHashMap<>();
        for (int num : arr) {
            freq.merge(num, 1, Integer::sum);
        }
        return freq;
    }

    public static boolean hasDuplicates(String[] arr) {
        Set<String> seen = new HashSet<>();
        for (String s : arr) {
            if (!seen.add(s)) {
                return true;
            }
        }
        return false;
    }

    public static Set<String> findDuplicates(String[] arr) {
        Set<String> seen = new HashSet<>();
        Set<String> duplicates = new LinkedHashSet<>();
        for (String s : arr) {
            if (!seen.add(s)) {
                duplicates.add(s);
            }
        }
        return duplicates;
    }

    public static Map<String, Integer> frequencyMap(String[] arr) {
        Map<String, Integer> freq = new LinkedHashMap<>();
        for (String s : arr) {
            freq.merge(s, 1, Integer::sum);
        }
        return freq;
    }

    // ---------- Approach 2: Sorting-based (O(n log n) time) ----------

    public static List<Integer> findDuplicatesBySorting(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);

        List<Integer> duplicates = new ArrayList<>();
        for (int i = 1; i < copy.length; i++) {
            if (copy[i] == copy[i - 1]) {
                if (duplicates.isEmpty() || duplicates.get(duplicates.size() - 1) != copy[i]) {
                    duplicates.add(copy[i]);
                }
            }
        }
        return duplicates;
    }

    // ---------- Interactive CLI ----------

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Duplicate Detector (Java DSA Project) ===");
        printHelp();

        while (true) {
            System.out.print("\n> ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            String cmd = parts[0].toLowerCase();

            switch (cmd) {
                case "numbers": {
                    if (parts.length < 2) {
                        System.out.println("Usage: numbers <n1> <n2> ...");
                        break;
                    }
                    int[] nums = parseInts(parts);
                    if (nums == null) break;
                    analyzeNumbers(nums);
                    break;
                }

                case "words": {
                    if (parts.length < 2) {
                        System.out.println("Usage: words <w1> <w2> ...");
                        break;
                    }
                    String[] words = Arrays.copyOfRange(parts, 1, parts.length);
                    analyzeWords(words);
                    break;
                }

                case "demo":
                    runDemo();
                    break;

                case "help":
                    printHelp();
                    break;

                case "exit":
                case "quit":
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Unknown command. Type 'help' to see options.");
            }
        }
    }

    private static int[] parseInts(String[] parts) {
        int[] nums = new int[parts.length - 1];
        try {
            for (int i = 1; i < parts.length; i++) {
                nums[i - 1] = Integer.parseInt(parts[i]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid integers only.");
            return null;
        }
        return nums;
    }

    private static void analyzeNumbers(int[] nums) {
        System.out.println("Input: " + Arrays.toString(nums));
        System.out.println("Has duplicates? " + hasDuplicates(nums));
        System.out.println("Duplicate values (HashSet approach): " + findDuplicates(nums));
        System.out.println("Duplicate values (sorting approach): " + findDuplicatesBySorting(nums));
        System.out.println("Frequency map: " + frequencyMap(nums));
    }

    private static void analyzeWords(String[] words) {
        System.out.println("Input: " + Arrays.toString(words));
        System.out.println("Has duplicates? " + hasDuplicates(words));
        System.out.println("Duplicate values: " + findDuplicates(words));
        System.out.println("Frequency map: " + frequencyMap(words));
    }

    private static void printHelp() {
        System.out.println("\nCommands:");
        System.out.println("  numbers <n1> <n2> ...  - analyze a list of integers (e.g. numbers 1 2 2 3 4 4 4)");
        System.out.println("  words <w1> <w2> ...    - analyze a list of words (e.g. words apple mango apple kiwi)");
        System.out.println("  demo                   - run a scripted example automatically");
        System.out.println("  exit                   - quit the program");
    }

    private static void runDemo() {
        System.out.println("\n--- Running scripted demo ---");
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println("Sample array: " + Arrays.toString(nums));
        analyzeNumbers(nums);

        String[] words = {"apple", "mango", "banana", "apple", "kiwi", "mango", "mango"};
        System.out.println("\nSample words: " + Arrays.toString(words));
        analyzeWords(words);
        System.out.println("--- Demo complete ---");
    }
}
