class Solution {
    public int solution(int[] rank, boolean[] attendance) {
        int[] selected = new int[3];
        int index = 0;
        
        for (int i = 1; i <= rank.length; i++) {
            for (int j = 0; j < rank.length; j++) {
                if (rank[j] == i && attendance[j]) {
                    selected[index++] = j;
                }

                if (index == 3) {
                    return 10000 * selected[0] + 100 * selected[1] + selected[2];
                }
            }
        }
        
        return 0;
    }
}