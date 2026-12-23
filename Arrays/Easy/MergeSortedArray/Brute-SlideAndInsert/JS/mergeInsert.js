// merge: both lists end up in nums1, sorted
function merge(nums1, m, nums2, n) {
    // take the numbers of the second list, one by one
    for (let second = 0; second < n; second++) {
        const number = nums2[second];
        // start at the next empty seat
        let seat = m + second;
        // slide every bigger number one seat right
        while (seat > 0 && nums1[seat - 1] > number) {
            nums1[seat] = nums1[seat - 1];
            seat--;
        }
        // now the number goes in
        nums1[seat] = number;
    }
}

{ const arg0 = [1, 2, 3, 0, 0, 0]; const arg1 = 3; const arg2 = [2, 5, 6]; const arg3 = 3; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [1]; const arg1 = 1; const arg2 = []; const arg3 = 0; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [0]; const arg1 = 0; const arg2 = [1]; const arg3 = 1; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [2, 5, 9, 12, 0, 0, 0]; const arg1 = 4; const arg2 = [1, 7, 8]; const arg3 = 3; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [2, 5, 9, 0, 0]; const arg1 = 3; const arg2 = [1, 7]; const arg3 = 2; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [-4, 0, 0, 0]; const arg1 = 2; const arg2 = [0, 5]; const arg3 = 2; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
{ const arg0 = [0, 0]; const arg1 = 0; const arg2 = [3, 6]; const arg3 = 2; merge(arg0, arg1, arg2, arg3); console.log(JSON.stringify(arg0).replace(/,/g, ', ')); }
