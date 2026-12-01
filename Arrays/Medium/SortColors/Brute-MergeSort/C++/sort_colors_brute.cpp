#include <iostream>
#include <utility>
#include <vector>
using namespace std;

class Solution {
public:
    // merge: temp pile, a finger on each half
    void merge(vector<int>& nums, int start, int middle, int end) {
        vector<int> temp(end - start + 1);
        int left = start;
        int right = middle + 1;
        int spot = 0;
        // copy the smaller front into temp
        while (left <= middle && right <= end) {
            if (nums[left] <= nums[right]) {
                temp[spot] = nums[left];
                left++;
            } else {
                temp[spot] = nums[right];
                right++;
            }
            spot++;
        }
        // copy the leftovers
        while (left <= middle) {
            temp[spot] = nums[left];
            left++;
            spot++;
        }
        while (right <= end) {
            temp[spot] = nums[right];
            right++;
            spot++;
        }
        // copy temp back into nums, from start
        for (int copy = 0; copy < (int) temp.size(); copy++) {
            nums[start + copy] = temp[copy];
        }
    }

    void sliceMerge(vector<int>& nums, int start, int end) {
        // slice till one number is left
        if (start >= end) {
            return;
        }
        // find the middle
        int middle = start + (end - start) / 2;
        // slice left, slice right
        sliceMerge(nums, start, middle);
        sliceMerge(nums, middle + 1, end);
        // merge the two sorted halves
        merge(nums, start, middle, end);
    }

    // slice and merge the whole range
    void mergeSort(vector<int>& nums) {
        int start = 0;
        int end = (int) nums.size() - 1;
        sliceMerge(nums, start, end);
    }

    // sortColors: just Merge Sort
    void sortColors(vector<int>& nums) {
        mergeSort(nums);
    }
};

void print(const vector<int>& nums) {
    cout << "[";
    for (size_t spot = 0; spot < nums.size(); spot++) {
        cout << (spot ? ", " : "") << nums[spot];
    }
    cout << "]" << endl;
}

// Run it locally: g++ sort_colors_brute.cpp -o sort_colors && ./sort_colors
int main() {
    vector<int> example1 = {2, 0, 2, 1, 1, 0};
    Solution().sortColors(example1);
    print(example1);
    vector<int> example2 = {2, 0, 1};
    Solution().sortColors(example2);
    print(example2);
}
