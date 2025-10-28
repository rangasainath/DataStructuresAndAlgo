package org.saijava;

public class LibraryTest {
    int    val1=32;
    long   val2=33;
    float  val3=34;
    double val4=35;
    String val5 ="character";
    char val6 ='c';

    Integer var1 =  35;
    String  var2 = "string";
    Character var3 = 'c';
//    Long   var4 = 4456789;
    Double  var5 =67.900;
//    Float   var6 = 34.0600;

    public int getVal1() {
        return val1;
    }
    public void printValues(){
//        System.out.println(var1+""+var2+""+var3+""+var4+""+var5+""+var6);
        System.out.println(val1+""+val2+""+val3+""+val4+""+val5+""+val6);
    }
}
