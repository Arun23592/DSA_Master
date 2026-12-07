package EY;

public class GenerateSequence {


    public static void generateSequence(int start, int end){
        int high = start;
        int low = end;

        while(high > low){

            System.out.print(high+ " ");

            System.out.print(low+ " ");

            high -= end;
            low += end;
        }

    }


    public static void main(String[] args){
        int start = 100;
        int end = 10;

        generateSequence(start, end);
    }
}

/**
 *
 *
 * OPtimal Solution :: TWO POINTERS
 *
 * We have two pointers:
 * - high = 100
 * - low = 10
 * After every iteration:   
 * - high -= 10
 * - low += 10
 * We alternate printing high and low.
 *
 * Dry run:
 * Iteration	High	Low	Output
 * 1	100	10	100, 10
 * 2	90	20	90, 20
 * 3	80	30	80, 30
 * 4	70	40	70, 40
 * 5	60	50	60, 50
 * Stop	50	60	High crossed low
 *
 * The complete sequence if we continue until the pointers cross is:
 * 100, 10, 90, 20, 80, 30, 70, 40, 60, 50
 *
 *
 * The requested example shows the first three pairs.
 *
 *
 *
 *
 * Complexity
 * Approach	Time	Space
 * Two pointers (while)	O(n)	O(1)
 * Fixed pairs (for)	O(k)	O(1)
 * Store in list/array	O(k)	O(k)
 *
 * Here, k is the number of pairs.
 *
 *
 *
 *
 * */