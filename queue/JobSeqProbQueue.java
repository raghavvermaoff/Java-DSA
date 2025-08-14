import java.util.*;

class Job {
    char id;
    int deadline, profit;
    Job(char id, int d, int p) {
        this.id = id;
        this.deadline = d;
        this.profit = p;
    }
}

public class JobSeqProbQueue {
    public static void schedule(Job[] jobs) {
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit); // Sort by profit

        int n = jobs.length;
        boolean[] slot = new boolean[n];
        char[] result = new char[n];

        for (int i = 0; i < n; i++) {
            for (int j = Math.min(n, jobs[i].deadline) - 1; j >= 0; j--) {
                if (!slot[j]) {
                    slot[j] = true;
                    result[j] = jobs[i].id;
                    break;
                }
            }
        }

        System.out.print("Scheduled Jobs: ");
        for (char c : result)
            if (c != '\0')
                System.out.print(c + " ");
    }

    public static void main(String[] args) {
        Job[] jobs = {
            new Job('a', 4, 20),
            new Job('b', 1, 10),
            new Job('c', 1, 40),
            new Job('d', 1, 30)
        };
        schedule(jobs); // Output: c a
    }
}
