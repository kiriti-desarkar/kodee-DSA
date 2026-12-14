# R1 Optimal: merge sort that counts while it merges
```
inversionCount(arr):
    return sortCount(arr, 0, size - 1)              (count in long)

sortCount(arr, left, right):
    if left >= right: return 0                      (one number has no pairs)
    mid = left + (right - left) / 2
    pairs = sortCount(arr, left, mid) + sortCount(arr, mid + 1, right)
    return pairs + mergeCount(arr, left, mid, right)

mergeCount(arr, left, mid, right):
    merged = [], leftSpot = left, rightSpot = mid + 1, pairs = 0
    while both halves have numbers:
        if arr[leftSpot] <= arr[rightSpot]: take the left one       (no count)
        else:
            pairs += mid - leftSpot + 1                              (every left number still waiting)
            take the right one
    take the leftovers of each half
    copy merged back into arr[left .. right]
    return pairs
```
Every pair is counted once: inside a half further down, or across in exactly one merge.
O(n log n) time, O(n) extra space.
