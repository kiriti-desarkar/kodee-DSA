// merge: both lists end up in nums1, sorted
function merge(nums1, m, nums2, n) {
    // copy the real numbers of the first list
    const helper = nums1.slice(0, m);
    // start at the first number of each list
    let first = 0;
    let second = 0;
    // and at the first seat
    let seat = 0;
    // until every seat is full
    while (seat < m + n) {
        // the smaller one takes the seat
        if (second === n || (first < m && helper[first] < nums2[second])) {
            nums1[seat] = helper[first];
            first++;
        } else {
            nums1[seat] = nums2[second];
            second++;
        }
        // next seat, one step right
        seat++;
    }
}

{ const arg0 = [1, 2, 3, 0, 0, 0]; const arg1 = 3; const arg2 = [2, 5, 6]; const arg3 = 3; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [1]; const arg1 = 1; const arg2 = []; const arg3 = 0; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [0]; const arg1 = 0; const arg2 = [1]; const arg3 = 1; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [2, 5, 9, 12, 0, 0, 0]; const arg1 = 4; const arg2 = [1, 7, 8]; const arg3 = 3; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [2, 5, 9, 0, 0]; const arg1 = 3; const arg2 = [1, 7]; const arg3 = 2; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [-4, 0, 0, 0]; const arg1 = 2; const arg2 = [0, 5]; const arg3 = 2; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [0, 0]; const arg1 = 0; const arg2 = [3, 6]; const arg3 = 2; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
