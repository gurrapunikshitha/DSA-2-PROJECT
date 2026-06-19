public class SportsAnalytics_C05 {

    // Athlete class
    static class Athlete {

        int athleteId;
        String athleteName;
        int score;

        Athlete(int athleteId, String athleteName, int score) {

            this.athleteId = athleteId;
            this.athleteName = athleteName;
            this.score = score;
        }
    }

    // Heapify function
    static void heapify(Athlete[] athletes, int n, int i) {

        int largest = i;

        int left = 2 * i + 1;

        int right = 2 * i + 2;

        if (left < n &&
                athletes[left].score > athletes[largest].score) {

            largest = left;
        }

        if (right < n &&
                athletes[right].score > athletes[largest].score) {

            largest = right;
        }

        if (largest != i) {

            Athlete temp = athletes[i];

            athletes[i] = athletes[largest];

            athletes[largest] = temp;

            heapify(athletes, n, largest);
        }
    }

    // Heap Sort
    static void heapSort(Athlete[] athletes) {

        int n = athletes.length;

        // Build Max Heap

        for (int i = n / 2 - 1; i >= 0; i--) {

            heapify(athletes, n, i);
        }

        // Sort

        for (int i = n - 1; i > 0; i--) {

            Athlete temp = athletes[0];

            athletes[0] = athletes[i];

            athletes[i] = temp;

            heapify(athletes, i, 0);
        }
    }

    // Display Rankings

    static void displayRankings(Athlete[] athletes) {

        System.out.println("\nTournament Rankings\n");

        int rank = 1;

        for (int i = athletes.length - 1; i >= 0; i--) {

            System.out.println(

                    "Rank " + rank

                    + " : "

                    + athletes[i].athleteName

                    + " (ID: "

                    + athletes[i].athleteId

                    + ")"

                    + " Score = "

                    + athletes[i].score
            );

            rank++;
        }

        System.out.println("\nTop Performer : "

                + athletes[athletes.length - 1].athleteName);
    }

    public static void main(String[] args) {

        System.out.println(

                "Sports Analytics - Athlete Performance & Tournament Management System");

        Athlete[] athletes = {

                new Athlete(101, "Rahul", 90),

                new Athlete(102, "Anjali", 75),

                new Athlete(103, "Vikram", 95),

                new Athlete(104, "Priya", 88),

                new Athlete(105, "Arjun", 82)
        };

        heapSort(athletes);

        displayRankings(athletes);
    }
}