
import java.util.Scanner;

class program346 {

    public static int Summation(int Arr[]) {
        int iCnt = 0;
        int iSum = 0;
        for (iCnt = 0; iCnt < Arr.length; iCnt++) {
            iSum = iSum + Arr[iCnt];
        }
        return iSum;
    }

    public static float Average(int Arr[]) {
        int iCnt = 0;
        int iSum = 0;
        for (iCnt = 0; iCnt < Arr.length; iCnt++) {
            iSum = iSum + Arr[iCnt];
        }
        return ((float) iSum / (float) Arr.length);
    }

    public static void main(String A[]) {

        int iCnt = 0;
        int iSize = 0;
        int iRet = 0;
        float fRet = 0.0f;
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
        iRet = Summation(ptr);
        System.out.println("Summation of elements:" + iRet);

        fRet = Average(ptr);
        System.out.println("Average of elements:" + fRet);

        //Step 3 Deallocate the memory
        scanner = null;
        ptr = null;
        System.gc();
    }
}
