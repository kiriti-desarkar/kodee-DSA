#include <bits/stdc++.h>
using namespace std;

// findErrorNums: the repeating number and the missing number
vector<int> findErrorNums(vector<int>& nums) {
    // what 1 to n should add up to (long long: the squares get big)
    long long n = nums.size();
    long long expectedSum = n * (n + 1) / 2;
    long long expectedSquares = n * (n + 1) * (2 * n + 1) / 6;
    // what nums really adds up to
    long long actualSum = 0;
    long long actualSquares = 0;
    for (int num : nums) {
        actualSum += num;
        actualSquares += num * num;
    }
    // two equations: repeating - missing, then repeating + missing
    long long diff = actualSum - expectedSum;
    long long total = (actualSquares - expectedSquares) / diff;
    // solve them
    int repeating = (total + diff) / 2;
    int missing = (total - diff) / 2;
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
