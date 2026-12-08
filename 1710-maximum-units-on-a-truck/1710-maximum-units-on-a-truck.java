class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
       Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));
         int sum = 0;
        for(int i = 0; i < boxTypes.length; i++) {
            int a = truckSize - boxTypes[i][0];
            if(a >= 0) {
                sum += boxTypes[i][0] * boxTypes[i][1];
                truckSize = a;
            }
            else {
                sum += truckSize * boxTypes[i][1];
                break;
            }
        }
        return sum;

    }
}