#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

class Solution {
public:
    // nextPermutation: the next bigger arrangement, in place
    void nextPermutation(vector<int>& nums) {
        // brute: every arrangement in a list, sorted smallest first
        vector<vector<int>> rows;
        vector<int> digits = nums;
        buildRows(digits, 0, rows);
        sort(rows.begin(), rows.end());
        // answer = the first row bigger than ours, else wrap to the smallest
        vector<int> answer = rows[0];
        for (vector<int>& row : rows) {
            if (row > nums) {
                answer = row;
                break;
            }
        }
        // copy the answer into nums
        nums = answer;
    }
    // buildRows: every number takes a turn in this place
    void buildRows(vector<int>& digits, int place, vector<vector<int>>& rows) {
        if (place == (int)digits.size()) {
            rows.push_back(digits);
            return;
        }
        for (int pick = place; pick < (int)digits.size(); pick++) {
            swap(digits[place], digits[pick]);
            buildRows(digits, place + 1, rows);
            swap(digits[place], digits[pick]);
        }
    }
};

// Run it locally: g++ -std=c++17 next_permutation_brute.cpp -o np && ./np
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
