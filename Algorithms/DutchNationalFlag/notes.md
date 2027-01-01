# Dutch National Flag Algorithm

> Author: Himanshi · Language: Java

## Introduction

Sorts an array containing only **0s, 1s and 2s** in a **single pass**, in place.

- **Invented by:** Edsger W. Dijkstra
- **Category:** Three-pointer partitioning
- **Key insight:** Partition the array into `[0s | 1s | 2s]`, like the three stripes of the Dutch flag.

## Complexity

| Metric | Value |
|--------|-------|
| Time   | `O(n)` |
| Space  | `O(1)` |

## Approaches

1. **Library sort:** `Arrays.sort(nums)` → `O(n log n)`
2. **Counting:** count, then rewrite → `O(n)`, two passes
3. **Dutch National Flag:** three pointers → `O(n)`, one pass

## Pointer Regions

| Range | Contents |
|-------|----------|
| `0 ... low-1` | all 0s |
| `low ... mid-1` | all 1s |
| `mid ... high` | not yet processed |
| `high+1 ... n-1` | all 2s |

## Pseudocode

```
function sortZeroOneTwo(nums):
    low = 0, mid = 0, high = nums.length - 1
    while mid <= high:
        if nums[mid] == 0:
            swap(nums[low], nums[mid])
            low++, mid++
        else if nums[mid] == 1:
            mid++
        else:
            swap(nums[mid], nums[high])
            high--
```

> **Why not increment `mid` after swapping a 2?** The value brought in from `high` is unprocessed, so it must be examined again.

## Java Implementation

```java
class Solution {
    public void sortZeroOneTwo(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
```

## Dry Run: `[2, 0, 1, 2, 0, 1]`

Pointers show values before the action; the array is shown after it.

| Step | low | mid | high | nums[mid] | Action | Array |
|------|-----|-----|------|-----------|--------|-------|
| 1 | 0 | 0 | 5 | 2 | swap mid/high, high-- | `[1,0,1,2,0,2]` |
| 2 | 0 | 0 | 4 | 1 | mid++ | `[1,0,1,2,0,2]` |
| 3 | 0 | 1 | 4 | 0 | swap low/mid, low++, mid++ | `[0,1,1,2,0,2]` |
| 4 | 1 | 2 | 4 | 1 | mid++ | `[0,1,1,2,0,2]` |
| 5 | 1 | 3 | 4 | 2 | swap mid/high, high-- | `[0,1,1,0,2,2]` |
| 6 | 1 | 3 | 3 | 0 | swap low/mid, low++, mid++ | `[0,0,1,1,2,2]` |
| 7 | 2 | 4 | 3 | - | loop ends (mid > high) | `[0,0,1,1,2,2]` |

## Use Cases

- Grouping data into three categories in place
- 3-way partitioning in QuickSort
- "Sort Colors" interview problem

## Pattern Clue

"Sort an array of only 0s, 1s and 2s" → Dutch National Flag
