#include <bits/stdc++.h>
using namespace std;

// count only: nothing moves
int countAcross(vector<int>& nums, int left, int mid, int right) {
    int pairs = 0;
    int rightSpot = mid + 1;
    for (int leftSpot = left; leftSpot <= mid; leftSpot++) {
        // walk while the left number is more than double
        while (rightSpot <= right && nums[leftSpot] > 2LL * nums[rightSpot]) {
            rightSpot++;
        }
        // everyone the finger passed is a pair
        pairs += rightSpot - (mid + 1);
    }
    return pairs;
}

// merge two sorted halves, no counting
void mergeHalves(vector<int>& nums, int left, int mid, int right) {
    vector<int> merged(right - left + 1);
    int leftSpot = left;
    int rightSpot = mid + 1;
    for (int spot = 0; spot < (int) merged.size(); spot++) {
        // the smaller front goes first
        if (rightSpot > right || (leftSpot <= mid && nums[leftSpot] <= nums[rightSpot])) {
            merged[spot] = nums[leftSpot];
            leftSpot++;
        } else {
            merged[spot] = nums[rightSpot];
            rightSpot++;
        }
    }
    // put the sorted numbers back
    for (int copy = 0; copy < (int) merged.size(); copy++) {
        nums[left + copy] = merged[copy];
    }
}

// sort left to right, and count its pairs
int sortCount(vector<int>& nums, int left, int right) {
    // one number has no pairs
    if (left >= right) {
        return 0;
    }
    // ask each half the same question
    int mid = left + (right - left) / 2;
    int pairs = sortCount(nums, left, mid);
    pairs += sortCount(nums, mid + 1, right);
    // first count across, then merge
    pairs += countAcross(nums, left, mid, right);
    mergeHalves(nums, left, mid, right);
    return pairs;
}

// reversePairs: count the pairs where the first is more than double the second
int reversePairs(vector<int>& nums) {
    return sortCount(nums, 0, (int) nums.size() - 1);
}

string show(int value) { return to_string(value); }
string show(long long value) { return to_string(value); }
string show(bool value) { return value ? "true" : "false"; }
string show(const string& value) { return "\"" + value + "\""; }
template <typename T> string show(const vector<T>& values) {
    string text = "[";
    for (size_t index = 0; index < values.size(); index++) {
        text += (index ? ", " : "") + show(values[index]);
    }
    return text + "]";
}

int main() {
    { auto arg0 = vector<int>{1, 3, 2, 3, 1}; cout << show(reversePairs(arg0)) << endl; }
    { auto arg0 = vector<int>{2, 4, 3, 5, 1}; cout << show(reversePairs(arg0)) << endl; }
    { auto arg0 = vector<int>{7, 3, 8, 2, 6, 1}; cout << show(reversePairs(arg0)) << endl; }
    { auto arg0 = vector<int>{9, 4, 5, 2, 8, 3}; cout << show(reversePairs(arg0)) << endl; }
    { auto arg0 = vector<int>{11, 10, 9, 8, 7, 6}; cout << show(reversePairs(arg0)) << endl; }
    { auto arg0 = vector<int>{-5, -5, -5, -5, -5, -5}; cout << show(reversePairs(arg0)) << endl; }
    { auto arg0 = vector<int>{2147483647, 2147483647}; cout << show(reversePairs(arg0)) << endl; }
    { auto arg0 = vector<int>{1}; cout << show(reversePairs(arg0)) << endl; }
    return 0;
}
