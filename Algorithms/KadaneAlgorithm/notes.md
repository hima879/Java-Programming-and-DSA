# Kadane's Algorithm

> Author: Himanshi · Language: Java

## Introduction

Kadane's Algorithm is a **Dynamic Programming** approach to find the **maximum sum of a contiguous subarray** (the array may include negatives).

- **Credited to:** Jay Kadane (devised in 1977)
- **Category:** Dynamic Programming / Greedy
- **Key insight:** At each index, either **extend** the current subarray or **start a new one** from the current element.

## Complexity

| Metric | Value |
|--------|-------|
| Time   | `O(n)`, single pass |
| Space  | `O(1)`, two variables |

## Approaches

1. **Brute force:** check every subarray using a running sum → `O(n²)`
2. **Divide and conquer:** best of left, right and crossing → `O(n log n)`
3. **Kadane's (optimal):** track a running sum → `O(n)` time, `O(1)` space

## Pseudocode

```
function kadane(arr):
    currentSum = arr[0]
    maxSum = arr[0]
    for i from 1 to arr.length - 1:
        currentSum = max(arr[i], currentSum + arr[i])
        maxSum = max(maxSum, currentSum)
    return maxSum
```

**Core recurrence:** `currentSum = max(element, currentSum + element)`

- If `currentSum + element` is larger, **extend** the subarray.
- If `element` alone is larger, **restart** here (the previous sum was negative).

## Java Implementation

```java
public class KadaneAlgorithm {
    public static int maxSubArraySum(int[] arr) {
        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Max Subarray Sum: " + maxSubArraySum(arr)); // 6
    }
}
```

## Dry Run: `[-2, 1, -3, 4, -1, 2, 1, -5, 4]`

| i | arr[i] | currentSum | maxSum |
|---|--------|------------|--------|
| 0 | -2 | -2 | -2 |
| 1 | 1  | 1  | 1 |
| 2 | -3 | -2 | 1 |
| 3 | 4  | 4  | 4 |
| 4 | -1 | 3  | 4 |
| 5 | 2  | 5  | 5 |
| 6 | 1  | 6  | 6 |
| 7 | -5 | 1  | 6 |
| 8 | 4  | 5  | 6 |

**Result:** `6`, from subarray `[4, -1, 2, 1]`

## Use Cases

- Best profit window over daily price changes
- Maximum intensity segment in signal or image processing
- Maximum scoring segment in DNA sequences
- Base for circular subarray and maximum product subarray problems

> **Note:** Initialize with `arr[0]`, not `0`. Otherwise an all-negative array wrongly returns `0`.

## Pattern Clue

"Maximum sum of a contiguous subarray" → Kadane's
