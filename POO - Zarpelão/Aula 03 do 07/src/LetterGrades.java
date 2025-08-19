import java.util.Scanner;

public class LetterGrades {
    public static void main(String[] args) {
        int total = 0;
        int aCount = 0;
        int bCount = 0;
        int cCount = 0;
        int dCount = 0;
        int eCount = 0;
        int fCount = 0;

        Scanner input = new Scanner(System.in);
        System.out.print("Digite uma nota de 1 a 100: ");
        int[] grade = new int[10];

        for (int i = 0; i < grade.length; i++) {
            grade[i] = input.nextInt();
        }
        for (int i = 0; i < grade.length; i++) {
        switch (grade[i] / 10) {
            case 10:
                ++aCount;
                break;
            case 9:
                ++aCount;
                break;
            case 8:
                ++bCount;
                break;
            case 7:
                ++bCount;
                break;
            case 6:
                ++cCount;
                break;
            case 5:
                ++cCount;
                break;
            case 4:
                ++dCount;
                break;
            case 3:
                ++dCount;
                break;
            case 2:
                ++eCount;
                break;
            case 1:
                ++fCount;
                break;
        }
    }
    }
}
