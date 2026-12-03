#include <iostream>
#include <vector>
using namespace std;

class Solution {
public:
    // maxSubArray: Kadane's, one running total, one pass
    int maxSubArray(vector<int>& nums) {
        // best starts at the first number, never 0
        int best = nums[0];
        int total = 0;
        for (int num : nums) {
            total += num;
            if (total > best) best = total;
            // a negative total only hurts what comes next
            if (total < 0) total = 0;
        }
        return best;
    }
};

// Run it locally: g++ max_sub_array_optimal.cpp -o max_sub_array_optimal && ./max_sub_array_optimal
int main() {
    vector<int> example1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    vector<int> example2 = {1};
    vector<int> example3 = {5, 4, -1, 7, 8};
    vector<int> example4 = {-4, -2, -7, -1, -5, -3};
    cout << Solution().maxSubArray(example1) << endl;
    cout << Solution().maxSubArray(example2) << endl;
    cout << Solution().maxSubArray(example3) << endl;
    cout << Solution().maxSubArray(example4) << endl;
}
