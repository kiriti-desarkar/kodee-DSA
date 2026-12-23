// merge: both lists end up in nums1, sorted
function merge(nums1, m, nums2, n) {
    // start at the last number of each list
    let first = m - 1;
    let second = n - 1;
    // and at the last empty seat
    let seat = m + n - 1;
    // while anyone in nums2 is waiting
    while (second >= 0) {
        // the bigger one takes the seat
        if (first >= 0 && nums1[first] > nums2[second]) {
            nums1[seat] = nums1[first];
            first--;
        } else {
            nums1[seat] = nums2[second];
            second--;
        }
        // next seat, one step left
        seat--;
    }
}

{ const arg0 = [1, 2, 3, 0, 0, 0]; const arg1 = 3; const arg2 = [2, 5, 6]; const arg3 = 3; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [1]; const arg1 = 1; const arg2 = []; const arg3 = 0; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [0]; const arg1 = 0; const arg2 = [1]; const arg3 = 1; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [2, 5, 9, 12, 0, 0, 0]; const arg1 = 4; const arg2 = [1, 7, 8]; const arg3 = 3; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [2, 5, 9, 0, 0]; const arg1 = 3; const arg2 = [1, 7]; const arg3 = 2; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [-4, 0, 0, 0]; const arg1 = 2; const arg2 = [0, 5]; const arg3 = 2; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [0, 0]; const arg1 = 0; const arg2 = [3, 6]; const arg3 = 2; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
