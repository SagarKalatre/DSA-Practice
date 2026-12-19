// package 16_12_26;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.*;

public class D_Merge_Overlapping_Intervals {

    public static void main(String[] args) {

        int[][] intervals = {
            {1, 3},
            {2, 6},
            {8, 10},
            {15, 18}
        };

        Arrays.sort(intervals, (a, b) ->
            Integer.compare(a[0], b[0])
        );

        ArrayList<int[]> result = new ArrayList<>();

        for (int i = 0; i < intervals.length; i++) {

            int start = intervals[i][0];
            int end = intervals[i][1];

            if (!result.isEmpty() &&
                start <= result.get(result.size() - 1)[1]) {

                result.get(result.size() - 1)[1] =
                    Math.max(result.get(result.size() - 1)[1], end);

            } else {
                result.add(new int[]{start, end});
            }
        }

        System.out.println("Merged Intervals:");

        for (int[] interval : result) {
            System.out.println(
                "[" + interval[0] + ", " + interval[1] + "]"
            );
        }
    }
}
