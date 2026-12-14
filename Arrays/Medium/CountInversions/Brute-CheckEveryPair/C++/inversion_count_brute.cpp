#include <bits/stdc++.h>
using namespace std;

// inversionCount: count the pairs that are out of order
int inversionCount(vector<int>& arr) {
    // brute: check every pair
    long long pairs = 0;
    for (int first = 0; first < (int) arr.size(); first++) {
        for (int second = first + 1; second < (int) arr.size(); second++) {
            if (arr[first] > arr[second]) {
                pairs++;
            }
        }
    }
    return (int) pairs;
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
    { auto arg0 = vector<int>{2, 4, 1, 3, 5}; cout << show(inversionCount(arg0)) << endl; }
    { auto arg0 = vector<int>{2, 3, 4, 5, 6}; cout << show(inversionCount(arg0)) << endl; }
    { auto arg0 = vector<int>{10, 10, 10}; cout << show(inversionCount(arg0)) << endl; }
    { auto arg0 = vector<int>{7, 3, 8, 2, 6, 1}; cout << show(inversionCount(arg0)) << endl; }
    { auto arg0 = vector<int>{2, 6, 4, 9, 4, 7}; cout << show(inversionCount(arg0)) << endl; }
    { auto arg0 = vector<int>{6, 5, 4, 3, 2, 1}; cout << show(inversionCount(arg0)) << endl; }
    { auto arg0 = vector<int>{1}; cout << show(inversionCount(arg0)) << endl; }
    return 0;
}
