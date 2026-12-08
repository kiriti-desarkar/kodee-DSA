// majorityElement: every number that shows up more than n / 3 times
function majorityElement(nums) {
    // vote: guess two candidates; a different number takes one vote off each
    let candidateA = 0;
    let votesA = 0;
    let candidateB = 0;
    let votesB = 0;
    for (const num of nums) {
        if (num === candidateA) {
            votesA++;
        } else if (num === candidateB) {
            votesB++;
        } else if (votesA === 0) {
            candidateA = num;
            votesA = 1;
        } else if (votesB === 0) {
            candidateB = num;
            votesB = 1;
        } else {
            votesA--;
            votesB--;
        }
    }
    // check: count the two survivors
    let countA = 0;
    let countB = 0;
    for (const num of nums) {
        if (num === candidateA) {
            countA++;
        } else if (num === candidateB) {
            countB++;
        }
    }
    // keep the ones above n / 3
    const limit = Math.floor(nums.length / 3);
    const result = [];
    if (countA > limit) {
        result.push(candidateA);
    }
    if (countB > limit) {
        result.push(candidateB);
    }
    return result;
}

console.log(JSON.stringify(majorityElement([3, 2, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1, 1, 1, 3, 3, 2, 2, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1, 1, 2, 2, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([0, 0, 0])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1, 2, 3, 1, 2, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1, 2, 3, 3, 3, 3])).replace(/,/g, ', '));
