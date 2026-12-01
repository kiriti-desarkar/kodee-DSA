#include <iostream>
#include <utility>
#include <vector>
using namespace std;

class Solution {
public:
    // sortColors: count, then write back
    void sortColors(vector<int>& nums) {
        // count each value
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;
        for (int scan = 0; scan < (int) nums.size(); scan++) {
            if (nums[scan] == 0) {
                count0++;
            } else if (nums[scan] == 1) {
                count1++;
            } else {
                count2++;
            }
        }
        // write count0 zeros from the front
        int write = 0;
        while (count0 > 0) {
            nums[write] = 0;
            write++;
            count0--;
        }
        // then count1 ones
        while (count1 > 0) {
            nums[write] = 1;
            write++;
            count1--;
        }
        // then count2 twos
        while (count2 > 0) {
            nums[write] = 2;
            write++;
            count2--;
        }
    }
};

void print(const vector<int>& nums) {
    cout << "[";
    for (size_t spot = 0; spot < nums.size(); spot++) {
        cout << (spot ? ", " : "") << nums[spot];
    }
    cout << "]" << endl;
}

// Run it locally: g++ sort_colors_better.cpp -o sort_colors && ./sort_colors
int main() {
    vector<int> example1 = {2, 0, 2, 1, 1, 0};
    Solution().sortColors(example1);
    print(example1);
    vector<int> example2 = {2, 0, 1};
    Solution().sortColors(example2);
    print(example2);
}
