#include <bits/stdc++.h>
using namespace std;

// no negative numbers in this version
int longestSubarray(vector<int>& arr, int k) {
    int start = 0;
    int total = 0;
    int longest = 0;
    for (int end = 0; end < (int) arr.size(); end++) {
        total += arr[end];
        // too much? drop from the left
        while (total > k && start <= end) {
            total -= arr[start];
            start++;
        }
        if (total == k) {
            longest = max(longest, end - start + 1);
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
    { auto arg0 = vector<int>{4, 1, 2, 6, 3, 1, 5}; auto arg1 = 10; cout << show(longestSubarray(arg0, arg1)) << endl; }
    { auto arg0 = vector<int>{12, 4, 6}; auto arg1 = 10; cout << show(longestSubarray(arg0, arg1)) << endl; }
    { auto arg0 = vector<int>{4, 4, 4}; auto arg1 = 10; cout << show(longestSubarray(arg0, arg1)) << endl; }
    { auto arg0 = vector<int>{0, 0, 5, 0, 0}; auto arg1 = 5; cout << show(longestSubarray(arg0, arg1)) << endl; }
    { auto arg0 = vector<int>{0, 0, 0}; auto arg1 = 0; cout << show(longestSubarray(arg0, arg1)) << endl; }
    return 0;
}
