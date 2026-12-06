#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

class Solution {
public:
    // nextPermutation: the next bigger arrangement, in place
    void nextPermutation(vector<int>& nums) {
        // pivot = from the right, the first number smaller than its right neighbour
        int pivot = (int)nums.size() - 2;
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) {
            pivot--;
        }
        // a pivot? swap it with the first bigger number from the right
        if (pivot >= 0) {
            int swapWith = (int)nums.size() - 1;
            while (nums[swapWith] <= nums[pivot]) {
                swapWith--;
            }
            swap(nums[pivot], nums[swapWith]);
        }
        // the tail is still falling: reverse it, smallest first
        int left = pivot + 1;
        int right = (int)nums.size() - 1;
        while (left < right) {
            swap(nums[left], nums[right]);
            left++;
            right--;
        }
    }
};

// Run it locally: g++ -std=c++17 next_permutation_optimal.cpp -o np && ./np
void run(vector<int> nums) {
    Solution().nextPermutation(nums);
    for (size_t place = 0; place < nums.size(); place++) cout << (place ? " " : "") << nums[place];
    cout << "\n";
}

int main() {
    run({1, 2, 3});
    run({3, 2, 1});
    run({1, 1, 5});
    run({2, 4, 5, 3, 1});
}
