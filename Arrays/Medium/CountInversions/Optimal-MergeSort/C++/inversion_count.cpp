#include <bits/stdc++.h>
using namespace std;

// merge two sorted halves, counting across them
long long mergeCount(vector<int>& arr, int left, int mid, int right) {
    vector<int> merged(right - left + 1);
    int leftSpot = left;
    int rightSpot = mid + 1;
    int spot = 0;
    long long pairs = 0;
    // the smaller front goes first
    while (leftSpot <= mid && rightSpot <= right) {
        if (arr[leftSpot] <= arr[rightSpot]) {
            merged[spot] = arr[leftSpot];
            leftSpot++;
        } else {
            // every left number still waiting is bigger
            pairs += mid - leftSpot + 1;
            merged[spot] = arr[rightSpot];
            rightSpot++;
        }
        spot++;
    }
    // copy the leftovers
    while (leftSpot <= mid) {
        merged[spot] = arr[leftSpot];
        leftSpot++;
        spot++;
    }
    while (rightSpot <= right) {
        merged[spot] = arr[rightSpot];
        rightSpot++;
        spot++;
    }
    // put the sorted numbers back
    for (int copy = 0; copy < (int) merged.size(); copy++) {
        arr[left + copy] = merged[copy];
    }
    return pairs;
}

// sort left to right, and count its pairs
long long sortCount(vector<int>& arr, int left, int right) {
    // one number has no pairs
    if (left >= right) {
        return 0;
    }
    // ask each half the same question
    int mid = left + (right - left) / 2;
    long long pairs = sortCount(arr, left, mid);
    pairs += sortCount(arr, mid + 1, right);
    // then count across the two sorted halves
    pairs += mergeCount(arr, left, mid, right);
    return pairs;
}

// inversionCount: count the pairs that are out of order
int inversionCount(vector<int>& arr) {
    // count in long long: it can pass two billion
    long long pairs = sortCount(arr, 0, (int) arr.size() - 1);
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
