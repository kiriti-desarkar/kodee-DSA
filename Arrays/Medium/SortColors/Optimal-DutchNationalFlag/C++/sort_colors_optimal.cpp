#include <iostream>
#include <utility>
#include <vector>
using namespace std;

class Solution {
public:
    // sortColors: three pointers, one pass
    void sortColors(vector<int>& nums) {
        // low = next 0 spot, high = next 2 spot, mid reads
        int low = 0;
        int mid = 0;
        int high = (int) nums.size() - 1;
        // until the unchecked zone is empty
        while (mid <= high) {
            if (nums[mid] == 0) {
                // a 0: swap it to low, both move on
                swap(nums[low], nums[mid]);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                // a 1: already in the middle, move on
                mid++;
            } else {
                // a 2: swap it to high, mid checks the new card
                swap(nums[mid], nums[high]);
                high--;
            }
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

// Run it locally: g++ sort_colors_optimal.cpp -o sort_colors && ./sort_colors
int main() {
    vector<int> example1 = {2, 0, 2, 1, 1, 0};
    Solution().sortColors(example1);
    print(example1);
    vector<int> example2 = {2, 0, 1};
    Solution().sortColors(example2);
    print(example2);
}
