
import java.util.Scanner;

class program344 {

    public static void main(String A[]) {

        int iCnt = 0;
        int iSize = 0;
        int ptr[] = null;
        Scanner scanner = null;
        scanner = new Scanner(System.in);

        // Step 1 Allocate the memory
        System.out.println("Enter the number of thr elements:");
        iSize = scanner.nextInt();

        ptr = new int[iSize];// java

        // Step2 USe the memory
        System.out.println("Enter the elements\n");
        for (iCnt = 0; iCnt < ptr.length; iCnt++) {
            ptr[iCnt] = scanner.nextInt();
        }
        System.out.println("Element of the array are:\n");
        for (iCnt = 0; iCnt < ptr.length; iCnt++) {
            System.out.println(ptr[iCnt]);
        }
        //Step 3 Deallocate the memory
        scanner = null;
        ptr = null;
        System.gc();
    }
}
