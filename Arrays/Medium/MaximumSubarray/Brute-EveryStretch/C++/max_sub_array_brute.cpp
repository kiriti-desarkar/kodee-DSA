#include <iostream>
#include <vector>
using namespace std;

class Solution {
public:
    // maxSubArray: every stretch, added from scratch
    int maxSubArray(vector<int>& nums) {
        int best = nums[0];
        for (int start = 0; start < (int) nums.size(); start++) {
            for (int end = start; end < (int) nums.size(); end++) {
                // add the stretch start..end from scratch
                int total = 0;
                for (int cell = start; cell <= end; cell++) total += nums[cell];
                if (total > best) best = total;
            }
        }
        return best;
    }
};

// Run it locally: g++ max_sub_array_brute.cpp -o max_sub_array_brute && ./max_sub_array_brute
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
