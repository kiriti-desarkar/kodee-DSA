#include <bits/stdc++.h>
using namespace std;

// length of the longest streak
int longestConsecutive(vector<int>& nums) {
    // a set: repeats fall out
    unordered_set<int> numbers(nums.begin(), nums.end());
    int longest = 0;
    // go over the set, not the list
    for (int number : numbers) {
        // no number before it? start here
        if (!numbers.count(number - 1)) {
            // count to the right
            int length = 1;
            while (numbers.count(number + length)) {
                length++;
            }
            // keep the longest
            longest = max(longest, length);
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
    { auto arg0 = vector<int>{100, 4, 200, 1, 3, 2}; cout << show(longestConsecutive(arg0)) << endl; }
    { auto arg0 = vector<int>{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}; cout << show(longestConsecutive(arg0)) << endl; }
    { auto arg0 = vector<int>{1, 0, 1, 2}; cout << show(longestConsecutive(arg0)) << endl; }
    { auto arg0 = vector<int>{12, 5, 3, 20, 6, 4, 13, 5}; cout << show(longestConsecutive(arg0)) << endl; }
    { auto arg0 = vector<int>{3, 3, 3, 4, 5, 6}; cout << show(longestConsecutive(arg0)) << endl; }
    { auto arg0 = vector<int>{0, -2, 1, -1, 3}; cout << show(longestConsecutive(arg0)) << endl; }
    { auto arg0 = vector<int>{}; cout << show(longestConsecutive(arg0)) << endl; }
    return 0;
}
