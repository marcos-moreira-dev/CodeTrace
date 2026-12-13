package com.mmdev.codetrace.media;

import java.util.List;
import java.util.concurrent.TimeUnit;

/** Bounded cancellation of the exact child process started by this application. */
final class OwnedMediaProcess {
    private OwnedMediaProcess() {}

    static void requestStop(Process process) {
        if (process == null) return;
        process.descendants().forEach(ProcessHandle::destroyForcibly);
        if (process.isAlive()) process.destroyForcibly();
    }

    /** Do not let an already interrupted worker skip the reaping step. */
    static boolean stopAndWait(Process process) {
        if (process == null) return true;
        boolean interrupted = Thread.interrupted();
        try {
            List<ProcessHandle> children = process.descendants().toList();
            children.forEach(ProcessHandle::destroyForcibly);
            if (process.isAlive()) process.destroyForcibly();
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(4);
            while (process.isAlive() || children.stream().anyMatch(ProcessHandle::isAlive)) {
                if (System.nanoTime() - deadline >= 0) return false;
                try { Thread.sleep(25); }
                catch (InterruptedException signal) { interrupted = true; }
            }
            return true;
        } catch (RuntimeException unavailable) {
            return false;
        } finally {
            if (interrupted) Thread.currentThread().interrupt();
        }
    }
}
