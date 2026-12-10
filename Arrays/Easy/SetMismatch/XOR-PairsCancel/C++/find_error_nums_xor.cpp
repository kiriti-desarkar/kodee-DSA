#include <bits/stdc++.h>
using namespace std;

// findErrorNums: the repeating number and the missing number
vector<int> findErrorNums(vector<int>& nums) {
    // xor 1 to n and every num: pairs cancel, repeating ^ missing is left
    int n = nums.size();
    int both = 0;
    for (int value = 1; value <= n; value++) {
        both ^= value;
    }
    for (int num : nums) {
        both ^= num;
    }
    // the lowest 1 bit of both: repeating and missing differ there
    int splitBit = both & -both;
    // xor each side of the split on its own: one of them per side
    int withBit = 0;
    int withoutBit = 0;
    for (int value = 1; value <= n; value++) {
        if ((value & splitBit) != 0) {
            withBit ^= value;
        } else {
            withoutBit ^= value;
        }
    }
    for (int num : nums) {
        if ((num & splitBit) != 0) {
            withBit ^= num;
        } else {
            withoutBit ^= num;
        }
    }
    // the one we find in nums is the repeat
    for (int num : nums) {
        if (num == withBit) {
            return {withBit, withoutBit};
        }
    }
    return {withoutBit, withBit};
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
