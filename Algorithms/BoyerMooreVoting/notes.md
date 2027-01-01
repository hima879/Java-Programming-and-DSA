# Boyer-Moore Voting Algorithm

> Author: Himanshi · Language: Java

## Introduction

Finds the **majority element**: one appearing **more than `n/2` times**.

- **Invented by:** Robert S. Boyer and J Strother Moore (1981)
- **Category:** Greedy / Cancellation
- **Key insight:** Pair up and cancel different elements. The majority survives because it outnumbers all others combined.

> **Important:** The result is only valid if a majority exists. If that isn't guaranteed, run a verification pass.

## Complexity

| Metric | Value |
|--------|-------|
| Time   | `O(n)` |
| Space  | `O(1)` |

## Approaches

1. **Brute force:** count each element's frequency → `O(n²)`
2. **Sorting:** the middle element is the majority → `O(n log n)`
3. **HashMap:** count frequencies → `O(n)` time, `O(n)` space
4. **Boyer-Moore (optimal):** cancellation voting → `O(n)` time, `O(1)` space

## Pseudocode

```
function majorityElement(nums):
    count = 0
    candidate = 0
    for each num in nums:
        if count == 0:
            candidate = num
            count = 1
        else if num == candidate:
            count++
        else:
            count--
    return candidate
```

| Condition | Action |
|-----------|--------|
| `count == 0` | New candidate, `count = 1` |
| `num == candidate` | `count++` (vote) |
| `num != candidate` | `count--` (cancel) |

## Java Implementation

```java
class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int candidate = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
                count = 1;
            } else if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }
}
```

## Dry Run: `[2, 2, 1, 1, 1, 2, 2]` (n = 7)

| i | nums[i] | candidate | count | Action |
|---|---------|-----------|-------|--------|
| 0 | 2 | 2 | 1 | new candidate |
| 1 | 2 | 2 | 2 | match |
| 2 | 1 | 2 | 1 | cancel |
| 3 | 1 | 2 | 0 | cancel |
| 4 | 1 | 1 | 1 | new candidate |
| 5 | 2 | 1 | 0 | cancel |
| 6 | 2 | 2 | 1 | new candidate |

**Result:** `2` (appears 4 times, which is more than 3.5)

## Verification Pass

Add this before returning if a majority is not guaranteed:

```java
int freq = 0;
for (int num : nums) if (num == candidate) freq++;
return (freq > nums.length / 2) ? candidate : -1;
```

Here `-1` means "no majority". If `-1` can be a real array value, signal it another way.

## Use Cases

- Finding a winner with more than half the votes
- Majority consensus in fault-tolerant systems
- Finding a dominant element in a data stream

## Pattern Clue

"Element appearing more than n/2 times" → Boyer-Moore
