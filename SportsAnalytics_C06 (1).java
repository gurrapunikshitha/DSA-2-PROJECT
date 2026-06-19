public class SportsAnalytics_C06 {

    // Athlete class

    static class Athlete {

        int athleteId;
        String athleteName;
        int trainingHours;
        int performanceScore;

        Athlete(int athleteId,
                String athleteName,
                int trainingHours,
                int performanceScore) {

            this.athleteId = athleteId;
            this.athleteName = athleteName;
            this.trainingHours = trainingHours;
            this.performanceScore = performanceScore;
        }
    }

    // 0/1 Knapsack

    static int knapsack(Athlete[] athletes, int capacity) {

        int n = athletes.length;

        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {

            for (int w = 0; w <= capacity; w++) {

                int weight = athletes[i - 1].trainingHours;

                int value = athletes[i - 1].performanceScore;

                if (weight <= w) {

                    dp[i][w] = Math.max(

                            value + dp[i - 1][w - weight],

                            dp[i - 1][w]
                    );

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println("\nSelected Athletes\n");

        int w = capacity;

        for (int i = n; i > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {

                System.out.println(

                        athletes[i - 1].athleteName

                        + " (ID: "

                        + athletes[i - 1].athleteId

                        + ")"

                        + " Training Hours = "

                        + athletes[i - 1].trainingHours

                        + " Performance Score = "

                        + athletes[i - 1].performanceScore
                );

                w = w - athletes[i - 1].trainingHours;
            }
        }

        return dp[n][capacity];
    }

    public static void main(String[] args) {

        System.out.println(

                "Sports Analytics - Athlete Performance & Tournament Management System");

        Athlete[] athletes = {

                new Athlete(101, "Rahul", 4, 80),

                new Athlete(102, "Anjali", 5, 90),

                new Athlete(103, "Vikram", 3, 70),

                new Athlete(104, "Priya", 2, 60),

                new Athlete(105, "Arjun", 6, 95)
        };

        int trainingCapacity = 10;

        int maximumScore = knapsack(

                athletes,

                trainingCapacity
        );

        System.out.println(

                "\nMaximum Performance Score = "

                + maximumScore
        );
    }
}