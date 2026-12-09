import java.util.*;


class program450 {
    public static void main(String A[]){

        //Non Synchronised
        TreeMap<Integer,String> tobj=new TreeMap<Integer,String>();

        tobj.put(13,"Rohit");
        tobj.put(14,"Pooja");
        tobj.put(11,"Amit");
        tobj.put(12,"Sagar"); 

        for(Map.Entry<Integer,String>eobj:tobj.entrySet()){
            System.out.println("Key:" +eobj.getKey()+ "Value:"+eobj.getValue());
        }

    }
}

