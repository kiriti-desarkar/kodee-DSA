#include <bits/stdc++.h>
using namespace std;

// findErrorNums: the repeating number and the missing number
vector<int> findErrorNums(vector<int>& nums) {
    // brute: for every value, walk the whole list and count its copies
    int n = nums.size();
    // two copies: the repeat; zero copies: the missing one
    int repeating = 0;
    int missing = 0;
    for (int value = 1; value <= n; value++) {
        int copies = 0;
        for (int num : nums) {
            if (num == value) {
                copies++;
            }
        }
        if (copies == 2) {
            repeating = value;
        } else if (copies == 0) {
            missing = value;
        }
    }
    return {repeating, missing};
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
    { auto arg0 = vector<int>{1, 2, 2, 4}; cout << show(findErrorNums(arg0)) << endl; }
    { auto arg0 = vector<int>{1, 1}; cout << show(findErrorNums(arg0)) << endl; }
    { auto arg0 = vector<int>{3, 1, 2, 5, 3, 6}; cout << show(findErrorNums(arg0)) << endl; }
    { auto arg0 = vector<int>{5, 2, 7, 8, 1, 3, 2, 6}; cout << show(findErrorNums(arg0)) << endl; }
    { auto arg0 = vector<int>{1, 3, 3}; cout << show(findErrorNums(arg0)) << endl; }
    { auto arg0 = vector<int>{2, 2}; cout << show(findErrorNums(arg0)) << endl; }
    { auto arg0 = vector<int>{3, 2, 2}; cout << show(findErrorNums(arg0)) << endl; }
    { auto arg0 = vector<int>{1, 5, 3, 2, 2}; cout << show(findErrorNums(arg0)) << endl; }
    return 0;
}
