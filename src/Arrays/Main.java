package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Arrayss arr = new Arrayss();
       int []numbers={1,2,3,4,5};

       // int []numbers2=new int[3];
        //arr.input(numbers2);

       // System.out.println("enter"+numbers2.length+" numbers:");
        //for (int i=0;i< numbers2.length;i++)
         //   numbers2[i]=scanner.nextInt();
        arr.Traversal(numbers);
        arr.update(numbers,2,7);
      //  arr.Traversal2(numbers);
       // arr.Traversal(numbers2);

        //System.out.println(Arrays.toString(numbers2));


    }

}
