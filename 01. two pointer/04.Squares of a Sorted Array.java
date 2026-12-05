

import java.util.*;

class Solution {
    public int[] sortedSquares(int[] nums) {
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for (int num : nums) {
            if (num < 0)
                neg.add(num);
            else
                pos.add(num);
        }

        int negSize = neg.size();
        int posSize = pos.size();

        if (negSize == 0) {
            for (int i = 0; i < posSize; i++)
                pos.set(i, pos.get(i) * pos.get(i));
            return pos.stream().mapToInt(Integer::intValue).toArray();
        }

        if (posSize == 0) {
            for (int i = 0; i < negSize; i++)
                neg.set(i, neg.get(i) * neg.get(i));
            Collections.reverse(neg);
            return neg.stream().mapToInt(Integer::intValue).toArray();
        }


        for (int i = 0; i < posSize; i++)
            pos.set(i, pos.get(i) * pos.get(i));

        for (int i = 0; i < negSize; i++)
            neg.set(i, neg.get(i) * neg.get(i));
        Collections.reverse(neg);

        // used two pointer approach to merge two sorted arrays
        int i = 0, j = 0, k = 0;
        int[] res = new int[negSize + posSize];
        
        while (i < negSize && j < posSize) {
            if (neg.get(i) < pos.get(j)) {
                res[k++] = neg.get(i++);
            } else {
                res[k++] = pos.get(j++);
            }
        }

        while (i < negSize) {
            res[k++] = neg.get(i++);
        }

        while (j < posSize) {
            res[k++] = pos.get(j++);
        }

        return res;
    }
}