#include <bits/stdc++.h>
using namespace std;

// maxProduct: the biggest product of neighbours in a row
int maxProduct(vector<int>& nums) {
    // best = the biggest product so far
    int best = nums[0];
    // biggest and smallest product ending here
    int biggest = nums[0];
    int smallest = nums[0];
    for (int spot = 1; spot < (int) nums.size(); spot++) {
        int number = nums[spot];
        // multiply both first, then change them
        int timesBiggest = biggest * number;
        int timesSmallest = smallest * number;
        // three choices: alone, times biggest, times smallest
        biggest = max({number, timesBiggest, timesSmallest});
        smallest = min({number, timesBiggest, timesSmallest});
        // a new record? keep it
        best = max(best, biggest);
    }
    return best;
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
    { auto arg0 = vector<int>{2, 3, -2, 4}; cout << show(maxProduct(arg0)) << endl; }
    { auto arg0 = vector<int>{-2, 0, -1}; cout << show(maxProduct(arg0)) << endl; }
    { auto arg0 = vector<int>{4, 2, -3, 5, 1, 3}; cout << show(maxProduct(arg0)) << endl; }
    { auto arg0 = vector<int>{-5}; cout << show(maxProduct(arg0)) << endl; }
    { auto arg0 = vector<int>{3, -2, 4, -1, 2}; cout << show(maxProduct(arg0)) << endl; }
    { auto arg0 = vector<int>{2, 3, -2, 4, -1, 0, 5}; cout << show(maxProduct(arg0)) << endl; }
    { auto arg0 = vector<int>{2, -1, -3, 4, -3, 0, 5}; cout << show(maxProduct(arg0)) << endl; }
    { auto arg0 = vector<int>{-1, -2, -3}; cout << show(maxProduct(arg0)) << endl; }
    { auto arg0 = vector<int>{0, -3}; cout << show(maxProduct(arg0)) << endl; }
    return 0;
}
