#include <bits/stdc++.h>
using namespace std;

// maxProduct: the biggest product of neighbours in a row
int maxProduct(vector<int>& nums) {
    // best = the biggest product so far
    int best = nums[0];
    // one product from the left, one from the right
    int fromLeft = 1;
    int fromRight = 1;
    for (int spot = 0; spot < (int) nums.size(); spot++) {
        // multiply from both ends
        fromLeft *= nums[spot];
        fromRight *= nums[(int) nums.size() - 1 - spot];
        // a new record? keep it
        best = max({best, fromLeft, fromRight});
        // after a zero, start again from one
        if (fromLeft == 0) {
            fromLeft = 1;
        }
        if (fromRight == 0) {
            fromRight = 1;
        }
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
