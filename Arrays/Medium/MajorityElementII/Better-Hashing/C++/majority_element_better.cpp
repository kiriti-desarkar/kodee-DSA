#include <bits/stdc++.h>
using namespace std;

// majorityElement: every number that shows up more than n / 3 times
vector<int> majorityElement(vector<int>& nums) {
    // keep the ones above n / 3
    int limit = (int)nums.size() / 3;
    vector<int> result;
    // better: a map counts every number; add it as it passes the limit
    unordered_map<int, int> copiesOf;
    for (int num : nums) {
        int copies = copiesOf[num] + 1;
        copiesOf[num] = copies;
        if (copies == limit + 1) {
            result.push_back(num);
        }
    }
    return result;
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
    { auto arg0 = vector<int>{3, 2, 3}; cout << show(majorityElement(arg0)) << endl; }
    { auto arg0 = vector<int>{1}; cout << show(majorityElement(arg0)) << endl; }
    { auto arg0 = vector<int>{1, 2}; cout << show(majorityElement(arg0)) << endl; }
    { auto arg0 = vector<int>{1, 1, 1, 3, 3, 2, 2, 2}; cout << show(majorityElement(arg0)) << endl; }
    { auto arg0 = vector<int>{1, 1, 2, 2, 2}; cout << show(majorityElement(arg0)) << endl; }
    { auto arg0 = vector<int>{0, 0, 0}; cout << show(majorityElement(arg0)) << endl; }
    { auto arg0 = vector<int>{1, 2, 3, 1, 2, 3}; cout << show(majorityElement(arg0)) << endl; }
    { auto arg0 = vector<int>{1, 2, 3, 3, 3, 3}; cout << show(majorityElement(arg0)) << endl; }
    return 0;
}
