// Submission 3 - Rabbit Problem
// Assumption: this is the classic Fibonacci rabbit-pair problem.
// Start with one young pair in month 1. Two months after a pair is born,
// it starts having one new pair each month. All pairs stay alive.
public class RabbitProblem {

    // Count the rabbit pairs in the given month.
    public static int rabbitPairs(int months) {
        if (months <= 0) {
            return 0;
        }
        if (months > 46) {
            // After month 46, the answer is too large for an int.
            throw new IllegalArgumentException("Use a month from 0 to 46.");
        }

        int previous = 0;
        int current = 1;
        for (int month = 2; month <= months; month++) {
            // Add the last two counts to get the next count.
            int next = previous + current;
            previous = current;
            current = next;
        }
        return current;
    }

    public static void main(String[] args) {
        System.out.println("Classic Fibonacci rabbit-pair problem");
        for (int month = 1; month <= 8; month++) {
            System.out.println("Month " + month + ": " + rabbitPairs(month) + " pair(s)");
        }
    }
}
