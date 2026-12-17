class Solution {
    public String[] solution(String[] picture, int k) {
        String[] answer = new String[picture.length * k];
        int index = 0;

        for (int i = 0; i < picture.length; i++) {
            String str = "";

            // 가로 확대
            for (int j = 0; j < picture[i].length(); j++) {
                for (int l = 0; l < k; l++) {
                    str += picture[i].charAt(j);
                }
            }

            // 세로 확대
            for (int m = 0; m < k; m++) {
                answer[index++] = str;
            }
        }

        return answer;
    }
}