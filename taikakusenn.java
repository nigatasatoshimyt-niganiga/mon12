import java.util.Scanner;

class taikakusenn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();   // 
     

        int count1 = 0;
        int count2 = 0;
        int count = 0;

        int[][] ss = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                ss[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i == j) {
                    count1 += ss[i][j];  
                }

            }

        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (j == N - 1 - i) {
                    count2 += ss[i][j];  
                }

            }

        }

        count = count1 + count2;

    if (N % 2 == 1) {
        count -= ss[N / 2][N - 2];
    } 

    System.out.println(count);

    }
}        