// [Platform]: Codetree
// [Problem ID]: CT_test-sum-of-specific-elements
// [Title]: 특정 원소들의 합
// [Level]: Easy
// [URL]: https://www.codetree.ai/ko/trails/complete/curated-cards/test-sum-of-specific-elements/description
// [Date]: 2026-12-03
// [Result]: AC
// [Method]: 
// [Attempts]: 
// [Minutes]: 
// [Trail]: Novice Low
// [Chapter]: 8. 2차원 배열
// [Lesson]: 1. 2차원 배열 입력
// [Key]: 2차원 배열, 주대각선 및 아래쪽 원소 합계
// [Complexity]: Time O(1) / Space O(1) (4x4 fixed; generalized O(n^2) time and space)
// [Pitfall]: j <= i 조건으로 주대각선 포함
// [Tags]: implementation, 2d-array

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] arr = new int[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j <= i; j++) {
                sum += arr[i][j];
            }
        }
        System.out.println(sum);
    }
}
