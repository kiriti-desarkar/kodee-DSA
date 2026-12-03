#include <iostream>
#include <vector>
using namespace std;

class Solution {
public:
    // maxSubArray: a running total for every start
    int maxSubArray(vector<int>& nums) {
        int best = nums[0];
        for (int start = 0; start < (int) nums.size(); start++) {
            // each start gets a fresh running total
            int total = 0;
            for (int end = start; end < (int) nums.size(); end++) {
                total += nums[end];
                if (total > best) best = total;
            }
        }
        return best;
    }
};

// Run it locally: g++ max_sub_array_better.cpp -o max_sub_array_better && ./max_sub_array_better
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
