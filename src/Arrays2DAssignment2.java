import java.sql.SQLOutput;
import java.util.Scanner;

public class Arrays2DAssignment2 {
    public static void main(String[] args) {
        int[][] integers = {
                {1, 2, 3, 4},
                {5, 6, 7, 8}
        };
        System.out.print("{");
        for (int i = 0; i < integers.length; i++) {
            for (int a = 0; a < integers[i].length; a++) {
                System.out.print(integers[i][a] + ",");

            }

        }
        System.out.println("}");
        for (int i = 0; i < integers.length; i++) {
            for (int a = 0; a < integers[i].length; a++) {
                System.out.print(integers[i][a] + ",");
                a++;
            }

        }
        System.out.println();
        int[] num = {1, 2, 3, 4, 5, 6, 7, 8};
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + ",");
            i++;
        }
        System.out.println();
        System.out.println();
        System.out.println("======Task2======");
        int[] num1 = {-53, -2, 3, 4, 5, 6, 7, -4, -13, -5};
        int sum = 0;
        for (int i = 0; i < num1.length; i++) {
            System.out.print(num1[i] + ",");
            if (num1[i] > 0) {
                sum += num1[i];
            }
        }
        System.out.println();
        System.out.println("Sum of positive numbers: " + sum);
        System.out.println();
        System.out.println("======Task3======");
        Scanner sc = new Scanner(System.in);
        int ask;
        int[] num2 = {ask = sc.nextInt(),ask = sc.nextInt(),ask = sc.nextInt(),ask = sc.nextInt(),ask = sc.nextInt(),ask = sc.nextInt(),ask = sc.nextInt(),ask = sc.nextInt()};
        System.out.print("{");
        int count = 0;
        for(int i = 0; i < num2.length; i++){
            System.out.print(num2[i]+ ",");
            if(num2[i] >= 10 && num2[i] <=20){
                count++;
            }

        }
        System.out.println("}");
        System.out.println("Count: " + count);
        System.out.println();
        System.out.println("======Task4======");
        int[] num3 = {1, 2, 3, 4, -6, 6, -1};
        int min = num3[0];
        int index = 0;
        for (int i = 0; i < num3.length; i++) {
            System.out.print(num3[i] + ",");
            if (num3[i] < min) {
                min = num3[i];
                index = i;
            }
        }
        System.out.println();
        System.out.print("Min: " + min);
        System.out.println(" " + "Index: " + index);
        System.out.println();
        System.out.println("======Task5======");
        int[] num4 = {1, 2, 3, 4, 5, 6};
        for (int i = 0; i < num4.length; i++) {
            System.out.print(num4[i] + ",");
        }
        System.out.println();
        for (int i = 0; i < num4.length; i++) {
            System.out.print((num4[i] + 5) + ",");
        }
        System.out.println();
        System.out.println();
        System.out.println("======Task6======");
        int[] num5 = {6, 2, 3, 4, 5, 6};
        int count2 = 0;
        for (int i = 0; i < num5.length; i++) {
            System.out.print(num5[i] + ",");
            if (num5[0] < num5[i]) {
                count2++;
            }
        }
        System.out.println();
        System.out.println("Count: " + count2);
        System.out.println();
        System.out.println("======Task7======");
        int[] num6 = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] even = new int[8];
        int count3 = 0;
        for (int i = 0; i < num6.length; i++) {
            System.out.print(num6[i] + " ");
            if (num6[i] % 2 == 0) {
                even[count3] = num6[i];
                count3++;
            }
        }
        System.out.println();
        for (int i = 0; i < count3; i++) {
            System.out.print(even[i] + " ");
        }
        System.out.println();
        System.out.println("======Task8======");
        int sum2 = 0;
        int[] num7 = {13,15,11,10,10,19,17};
        for (int i = 0; i < num7.length; i++) {
            System.out.print(num7[i] + ",");
            sum2+=num7[i];
        }
        double average = (sum2/num7.length);
        System.out.println();
        System.out.println("Average: " + average);
        int above = 0;
        for (int i = 0; i < num7.length; i++) {
            if(num7[i] > average){
                above++;
            }
        }
        System.out.println("Above: " + above);
        System.out.println();
        System.out.println("======Task9======");
        int[][] num8 = {
                {1, 2, 3},
                {4, 5, 6}
        };
        for (int i = 0; i < num8.length; i++) {
            for (int j = 0; j < num8[i].length; j++) {
                System.out.print(num8[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("======Task10======");
        int[][] matrix = {
                {0, 2, 3},
                {4, 0, 6},
                {0, 8, 0}
        };
        int count5 = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 0) {
                    count5++;
                }
            }
        }
        System.out.println("Zeros: " + count5);
    }
}
