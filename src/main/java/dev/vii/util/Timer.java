package dev.vii.util;

public class Timer {
	private static long startTime;
	private static long elapsedTime;
	private static boolean running = false;

	public static void start() {
		if (!running) {
			startTime = System.currentTimeMillis();
			running = true;
		}
	}

	public static void stop() {
		if (running) {
			elapsedTime += System.currentTimeMillis() - startTime;
			running = false;
		}
	}

	public static void reset() {
		stop();
		elapsedTime = 0;
	}

	public static long getElapsedTime() {
		return running ? elapsedTime + (System.currentTimeMillis() - startTime) : elapsedTime;
	}

	public static String getFormattedTime() {
		return getFormattedTime(getElapsedTime());
	}

	public static String getFormattedTime(long time) {
		long minutes = time / 60000;
		time -= minutes * 60000;
		long seconds = time / 1000;
		time -= seconds * 1000;
		long milliseconds = time;
		return String.format("%02d:%02d.%03d", minutes, seconds, milliseconds);
	}
}
