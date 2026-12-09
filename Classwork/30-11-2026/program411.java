
import java.util.*;

class program411 {

    public static void main(String A[]) {
        ArrayList<Float> aobj = new ArrayList<Float>();
        aobj.add(10.5f);
        aobj.add(20.5f);
        aobj.add(30.5f);
        aobj.add(40.5f);
        aobj.add(50.5f);

        System.out.println(aobj);
        System.out.println(aobj.size());//5
        System.out.println(aobj.contains(75.5f));//false
        System.out.println(aobj.get(2));//51
        aobj.remove(2); 
        System.out.println(aobj);

    }
}
