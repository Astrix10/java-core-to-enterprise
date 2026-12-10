package com.astrix.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;

/**
 * Demonstrates common Collection and Map contracts using Java 21.
 */
public final class CollectionsDemo {

    private CollectionsDemo() {
    }

    /** Domain value used to demonstrate comparator composition. */
    public record Student(String id, String name, int score) {
        public Student {
            if (id == null || id.isBlank() || name == null || name.isBlank()) {
                throw new IllegalArgumentException("id and name are required");
            }
        }
    }

    /**
     * Runs collection examples.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Ada", "Grace", "Ada"));
        System.out.println("List preserves duplicates: " + names);

        Set<String> uniqueInEncounterOrder = new LinkedHashSet<>(names);
        System.out.println("Unique, encounter order: " + uniqueInEncounterOrder);

        Set<String> sorted = new TreeSet<>(names);
        System.out.println("Unique, sorted: " + sorted);

        Map<String, Integer> frequencies = new HashMap<>();
        for (String name : names) {
            frequencies.merge(name, 1, Integer::sum);
        }
        System.out.println("Frequencies: " + frequencies);

        Comparator<Student> ranking = Comparator
                .comparingInt(Student::score)
                .reversed()
                .thenComparing(Student::name);
        List<Student> students = new ArrayList<>(List.of(
                new Student("S-2", "Grace", 95),
                new Student("S-1", "Ada", 95),
                new Student("S-3", "Linus", 88)));
        students.sort(ranking);
        System.out.println("Ranking: " + students);

        PriorityQueue<Integer> priorities = new PriorityQueue<>();
        priorities.addAll(List.of(8, 2, 5));
        System.out.print("Priority order: ");
        while (!priorities.isEmpty()) {
            System.out.print(priorities.poll() + " ");
        }
        System.out.println();

        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().equals("Ada")) {
                iterator.remove();
            }
        }
        System.out.println("After iterator removal: " + names);

        List<String> immutableSnapshot = List.copyOf(names);
        System.out.println("Snapshot: " + immutableSnapshot);
    }
}
