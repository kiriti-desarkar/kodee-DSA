#include <bits/stdc++.h>
using namespace std;

// majorityElement: every number that shows up more than n / 3 times
vector<int> majorityElement(vector<int>& nums) {
    // vote: guess two candidates; a different number takes one vote off each
    int candidateA = 0;
    int votesA = 0;
    int candidateB = 0;
    int votesB = 0;
    for (int num : nums) {
        if (num == candidateA) {
            votesA++;
        } else if (num == candidateB) {
            votesB++;
        } else if (votesA == 0) {
            candidateA = num;
            votesA = 1;
        } else if (votesB == 0) {
            candidateB = num;
            votesB = 1;
        } else {
            votesA--;
            votesB--;
        }
    }
    // check: count the two survivors
    int countA = 0;
    int countB = 0;
    for (int num : nums) {
        if (num == candidateA) {
            countA++;
        } else if (num == candidateB) {
            countB++;
        }
    }
    // keep the ones above n / 3
    int limit = (int)nums.size() / 3;
    vector<int> result;
    if (countA > limit) {
        result.push_back(candidateA);
    }
    if (countB > limit) {
        result.push_back(candidateB);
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
