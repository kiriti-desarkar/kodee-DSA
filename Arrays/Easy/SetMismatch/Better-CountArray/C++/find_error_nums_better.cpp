#include <bits/stdc++.h>
using namespace std;

// findErrorNums: the repeating number and the missing number
vector<int> findErrorNums(vector<int>& nums) {
    // better: count every number in a slot of its own
    int n = nums.size();
    vector<int> copiesOf(n + 1, 0);
    for (int num : nums) {
        copiesOf[num]++;
    }
    // two copies: the repeat; zero copies: the missing one
    int repeating = 0;
    int missing = 0;
    for (int value = 1; value <= n; value++) {
        if (copiesOf[value] == 2) {
            repeating = value;
        } else if (copiesOf[value] == 0) {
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
