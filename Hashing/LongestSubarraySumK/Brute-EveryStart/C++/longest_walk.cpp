#include <bits/stdc++.h>
using namespace std;

// try every start, walk to the end
int longestSubarray(vector<int>& arr, int k) {
    int longest = 0;
    for (int start = 0; start < (int) arr.size(); start++) {
        int total = 0;
        for (int end = start; end < (int) arr.size(); end++) {
            total += arr[end];
            if (total == k) {
                longest = max(longest, end - start + 1);
            }
        }
    }
    return longest;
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
    { auto arg0 = vector<int>{4, -2, 2, 6, 5, -1, 6}; auto arg1 = 10; cout << show(longestSubarray(arg0, arg1)) << endl; }
    { auto arg0 = vector<int>{10, 5, 2, 7, 1, -10}; auto arg1 = 15; cout << show(longestSubarray(arg0, arg1)) << endl; }
    { auto arg0 = vector<int>{-5, 8, -14, 2, 4, 12}; auto arg1 = -5; cout << show(longestSubarray(arg0, arg1)) << endl; }
    { auto arg0 = vector<int>{10, -10, 20, 30}; auto arg1 = 5; cout << show(longestSubarray(arg0, arg1)) << endl; }
    { auto arg0 = vector<int>{3, -3, 5}; auto arg1 = 0; cout << show(longestSubarray(arg0, arg1)) << endl; }
    { auto arg0 = vector<int>{4, -1, 6, 2, 3}; auto arg1 = 10; cout << show(longestSubarray(arg0, arg1)) << endl; }
    return 0;
}
