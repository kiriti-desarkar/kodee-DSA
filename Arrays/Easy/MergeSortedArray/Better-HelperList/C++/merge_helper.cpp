#include <bits/stdc++.h>
using namespace std;

// merge: both lists end up in nums1, sorted
void merge(vector<int>& nums1, int m, vector<int>& nums2, int n) {
    // copy the real numbers of the first list
    vector<int> helper(nums1.begin(), nums1.begin() + m);
    // start at the first number of each list
    int first = 0;
    int second = 0;
    // and at the first seat
    int seat = 0;
    // until every seat is full
    while (seat < m + n) {
        // the smaller one takes the seat
        if (second == n || (first < m && helper[first] < nums2[second])) {
            nums1[seat] = helper[first];
            first++;
        } else {
            nums1[seat] = nums2[second];
            second++;
        }
        // next seat, one step right
        seat++;
    }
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
    { auto arg0 = vector<int>{1, 2, 3, 0, 0, 0}; auto arg1 = 3; auto arg2 = vector<int>{2, 5, 6}; auto arg3 = 3; merge(arg0, arg1, arg2, arg3); cout << show(arg0) << endl; }
    { auto arg0 = vector<int>{1}; auto arg1 = 1; auto arg2 = vector<int>{}; auto arg3 = 0; merge(arg0, arg1, arg2, arg3); cout << show(arg0) << endl; }
    { auto arg0 = vector<int>{0}; auto arg1 = 0; auto arg2 = vector<int>{1}; auto arg3 = 1; merge(arg0, arg1, arg2, arg3); cout << show(arg0) << endl; }
    { auto arg0 = vector<int>{2, 5, 9, 12, 0, 0, 0}; auto arg1 = 4; auto arg2 = vector<int>{1, 7, 8}; auto arg3 = 3; merge(arg0, arg1, arg2, arg3); cout << show(arg0) << endl; }
    { auto arg0 = vector<int>{2, 5, 9, 0, 0}; auto arg1 = 3; auto arg2 = vector<int>{1, 7}; auto arg3 = 2; merge(arg0, arg1, arg2, arg3); cout << show(arg0) << endl; }
    { auto arg0 = vector<int>{-4, 0, 0, 0}; auto arg1 = 2; auto arg2 = vector<int>{0, 5}; auto arg3 = 2; merge(arg0, arg1, arg2, arg3); cout << show(arg0) << endl; }
    { auto arg0 = vector<int>{0, 0}; auto arg1 = 0; auto arg2 = vector<int>{3, 6}; auto arg3 = 2; merge(arg0, arg1, arg2, arg3); cout << show(arg0) << endl; }
    return 0;
}
