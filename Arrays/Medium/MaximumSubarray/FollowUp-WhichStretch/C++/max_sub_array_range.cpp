#include <iostream>
#include <vector>
using namespace std;

class Solution {
public:
    // maxSubArrayRange: Kadane's + where the best stretch starts and ends
    vector<int> maxSubArrayRange(vector<int>& nums) {
        int best = nums[0];
        int total = 0;
        // start = where the current stretch began
        int start = 0, bestStart = 0, bestEnd = 0;
        for (int end = 0; end < (int) nums.size(); end++) {
            total += nums[end];
            if (total > best) {
                best = total;
                bestStart = start;
                bestEnd = end;
            }
            // after a drop, the next stretch starts on the next number
            if (total < 0) {
                total = 0;
                start = end + 1;
            }
        }
        return {bestStart, bestEnd};
    }
};

// Run it locally: g++ max_sub_array_range.cpp -o max_sub_array_range && ./max_sub_array_range
int main() {
    vector<int> example1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    vector<int> example2 = {1};
    vector<int> example3 = {5, 4, -1, 7, 8};
    vector<int> example4 = {-4, -2, -7, -1, -5, -3};
    vector<int> stretch1 = Solution().maxSubArrayRange(example1);
    cout << "[" << stretch1[0] << ", " << stretch1[1] << "]" << endl;
    vector<int> stretch2 = Solution().maxSubArrayRange(example2);
    cout << "[" << stretch2[0] << ", " << stretch2[1] << "]" << endl;
    vector<int> stretch3 = Solution().maxSubArrayRange(example3);
    cout << "[" << stretch3[0] << ", " << stretch3[1] << "]" << endl;
    vector<int> stretch4 = Solution().maxSubArrayRange(example4);
    cout << "[" << stretch4[0] << ", " << stretch4[1] << "]" << endl;
}
