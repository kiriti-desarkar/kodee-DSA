#include <bits/stdc++.h>
using namespace std;

// reversePairs: count the pairs where the first is more than double the second
int reversePairs(vector<int>& nums) {
    // better: everyone before me waits on a sorted shelf
    vector<int> shelf;
    int pairs = 0;
    for (int number : nums) {
        // everyone above double is a pair
        auto above = upper_bound(shelf.begin(), shelf.end(), 2LL * number);
        pairs += shelf.end() - above;
        // put the number in its place
        auto spot = upper_bound(shelf.begin(), shelf.end(), number);
        shelf.insert(spot, number);
    }
    return pairs;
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
