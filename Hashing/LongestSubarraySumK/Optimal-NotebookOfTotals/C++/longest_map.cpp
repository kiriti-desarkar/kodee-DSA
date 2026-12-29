#include <bits/stdc++.h>
using namespace std;

// longest stretch that adds up to k
int longestSubarray(vector<int>& arr, int k) {
    // total -> the first place we saw it
    unordered_map<int, int> firstSeen;
    // a total of 0, before the first number
    firstSeen[0] = -1;
    int total = 0;
    int longest = 0;
    for (int end = 0; end < (int) arr.size(); end++) {
        total += arr[end];
        // was the total k lower before?
        if (firstSeen.count(total - k)) {
            longest = max(longest, end - firstSeen[total - k]);
        }
        // keep only the first place
        if (!firstSeen.count(total)) {
            firstSeen[total] = end;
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
