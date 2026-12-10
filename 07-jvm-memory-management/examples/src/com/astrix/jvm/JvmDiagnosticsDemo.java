package com.astrix.jvm;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * Prints JVM runtime information and demonstrates reference reachability.
 * Garbage-collection timing is intentionally not asserted.
 */
public final class JvmDiagnosticsDemo {

    private JvmDiagnosticsDemo() {
    }

    private static final class Sample {
        private final byte[] payload;

        private Sample(int size) {
            this.payload = new byte[size];
        }

        private int size() {
            return payload.length;
        }
    }

    /**
     * Runs the diagnostic demonstration.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();
        printMemory("initial", runtime);

        List<Sample> retained = new ArrayList<>();
        for (int index = 0; index < 10; index++) {
            retained.add(new Sample(64 * 1024));
        }

        WeakReference<Sample> weakReference = new WeakReference<>(retained.get(0));
        System.out.println("Retained sample bytes: " + retained.get(0).size());
        System.out.println("Weak reference initially present: " + (weakReference.get() != null));

        retained.clear();
        System.gc(); // Hint only; collection is not guaranteed or immediate.

        System.out.println("Weak reference after GC hint: " + (weakReference.get() != null));
        printMemory("after workload", runtime);
        System.out.println("JVM: " + System.getProperty("java.vm.name"));
        System.out.println("Java: " + Runtime.version());
        System.out.println("Processors visible: " + runtime.availableProcessors());
    }

    private static void printMemory(String label, Runtime runtime) {
        long used = runtime.totalMemory() - runtime.freeMemory();
        System.out.printf("%s: used=%d MiB, committed=%d MiB, max=%d MiB%n",
                label, toMiB(used), toMiB(runtime.totalMemory()), toMiB(runtime.maxMemory()));
    }

    private static long toMiB(long bytes) {
        return bytes / (1024L * 1024L);
    }
}
