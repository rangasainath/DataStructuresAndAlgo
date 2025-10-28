package org.saijava.Stringquestions;

import java.util.*;


import static java.util.Collections.swap;


public class Test2
{

        public static void main (String[] args)
        {
            Test2 t = new Test2();
//            t.sortGivenCustomeObject();
//             t.sortArrayOfStrings();
//            t.sortGivenCustomObjectBasedOnId();
//            t.sortGivenCustomObjectBasedOnAgeDescendingOrder();
//            t.sortGivenCustomeObject();
//            t.sortGivenCustomObjectBasedOnAgeDescendingOrder();
//              t.reverseAString();
//            t.reverseAList();
            t.verifyTwoStringsAreEqual();
            // call your functions here
        }


        // search for factorial in math lib
//       public void mathfunctions()
//       {
//           int mafun = Math.
//       }

    // math functions
        public static int findMinValueBetweenTwoIntegers()
        {
            int firstInteger = 10;
            int secondInteger = 100;


            // print min value from the given data
            if(firstInteger > secondInteger)
            {
               return firstInteger;
            }
            else
            {
                return secondInteger;
            }
        }


        public static int findMinValueInArray(){
            int[] arr = new int[]{20, 10, 30, 50, 3, 6, 80};
             int min= 2^32;



            // print min value from the given array
            for(int i=0;i< arr.length;i++)
            {
                if(arr[i]< min)
                    min=arr[i];
            }
            return min;
        }


        public static void sortArrayOfIntegers() {
            int[] arr = new int[]{20, 10, 5, 7, 30, 7, -90};


            // sort the array in ascending order and print the values
            int i = 0;
            int j = arr.length - 1;
            int temp;
//            while (i != j && i < arr.length - 1 && j >= 0) {
//                if (arr[i] > arr[j]) {
//                    temp = arr[i];
//                    arr[i] = arr[j];
//                    arr[j] = temp;
//                    i++;
//                }
//
//            }
            Arrays.stream(arr).sorted().toArray();

        }

        public static int[] sortArrayOfIntsDescending(){


            int[] array = new int[]{ 20, 10, 5, 7, 30, 7, -90 };


            // sort the array in descending order and print the values
            return Arrays.stream(array).sorted().toArray();
        }


        public static void sortArrayOfIntegersDescending(){
            // when using wrapper classes
            Integer[] arr = new Integer[]{ 20, 10, 5, 7, 30, 7, -90 };


            // sort the array in descending order and print the values
            Arrays.stream(arr).sorted((a,b)->b-a);
            System.out.println(arr);
        }


        // sort the array of integers, long, decimal in dec


        public static void sortArrayOfStrings(){
            String[] arr = new String[]{ "D", "A", "E", "B", "AB", "DA" };


            // sort the given array in ascending order
            Arrays.stream(arr).sorted();
            System.out.println(arr);
            //            Arrays.stream(arr).sorted((a,b)->{
            //                System.out.println(a.typeOf();
            ////                if(a.compareTo(b)){
            ////
            ////                    return 1;
            ////                }
            ////                else {
            ////                    return -1;
            ////                }
            //
            //            });
        }


        public static void sortArrayOfStringsDescending(){
            String[] arr = new String[]{ "D", "A", "E", "B", "AB", "DA" };


            // sort the given array in descending order
            //using Arrays class.
            Arrays.sort(arr,Collections.reverseOrder());

        }


        // sort the list of int, long, decimal, char,
        public static void sortListOfIntegers() {
            List<Integer> arr = new ArrayList<>(Arrays.asList(10, -5, 30, 20, 100));

            // sort the given list or collections in ascending
            Collections.sort(arr);
         }

        public static void sortListOfIntegersDescending(){
            List<Integer> arr = new ArrayList<>(Arrays.asList(10, -5, 30, 20, 100));
            Collections.sort(arr,Collections.reverseOrder());

            // sort the given list or collections in descending
        }




        // sort the custom class objects in ascending or descending by using comparator operator


        public void sortGivenCustomObjectBasedOnId(){
            List<Temp1> customerObjects = new ArrayList<>();
            customerObjects.add(new Temp1(3, "three", 25));
            customerObjects.add(new Temp1(2, "three", 25));
            customerObjects.add(new Temp1(1, "one", 30));
            customerObjects.add(new Temp1(4, "four", 20));

            // sort the given list of custom objects based on id
            Comparator<Temp1> externalComparator =  Comparator.comparingInt(Temp1::getId);
            Collections.sort(customerObjects,externalComparator);
            System.out.println(customerObjects);
        }


        public void sortGivenCustomObjectBasedOnAgeDescendingOrder(){
            List<Temp1> customerObjects = new ArrayList<>();
            customerObjects.add(new Temp1(3, "three", 25));
            customerObjects.add(new Temp1(2, "three", 25));
            customerObjects.add(new Temp1(1, "one", 30));
            customerObjects.add(new Temp1(4, "four", 20));
           Comparator<Temp1> extcomparator =  Comparator.comparingInt(Temp1::getAge);
           Collections.sort(customerObjects,extcomparator.reversed());
            // sort the given list of custom objects based on age descending order.
            System.out.println(customerObjects);
        }


        public void sortGivenCustomeObject(){


            List<Temp1> customerObjects = new ArrayList<>();
            customerObjects.add(new Temp1(3, "three", 25));
            customerObjects.add(new Temp1(2, "three", 25));
            customerObjects.add(new Temp1(1, "one", 30));
            customerObjects.add(new Temp1(4, "four", 20));


            // sort the given list of custom objects based on the age and if they have same age then with description
            // even if they have same description then with id
            Comparator<Temp1> agecomparator = Comparator.comparingInt(Temp1::getAge);
            Comparator<Temp1> desccomparator = Comparator.comparing(Temp1::getDescription);
            Comparator<Temp1> idcomparator = Comparator.comparing(Temp1::getId);
            Collections.sort(customerObjects, agecomparator.thenComparing(desccomparator).thenComparing(idcomparator));

            System.out.println(customerObjects);

        }

        public static void stringToCharacterArray(){
            String s = "this is a string";


            // convert the string to character array and print them
            char[] ch= s.toCharArray();
            System.out.println(ch);
        }


        public static void convertStringToLowerCase(){
            String s = "EnaofieoajeefIJFEJFLAJEFJMLMCOEIFJMnfenfaoefi";


            // convert string to lowercase and print
            s.toLowerCase();
            System.out.println(s);
        }


        public static void convertStringToUpperCase(){
            String s = "EnaofieoajeefIJFEJFLAJEFJMLMCOEIFJMnfenfaoefi";


            // convert string to upper case and print
            s.toUpperCase();
            System.out.println(s);
        }

         OptionalInt opInt;


        public static void filterLowerCaseLettersInString(){
            String s = "This is a String consists of CAPITAL and small CAse letters";


            List<Character> lowercaseChars = new  ArrayList<Character>();



            // add only lower case characters into the list

            System.out.println(lowercaseChars);
        }


        public static void filterUpperCaseLettersInString(){
            String s = "This is a String consists of CAPITAL and small CAse letters";


            List<Character> uppercaseChars = new ArrayList<>();


            // add only upper case characters into the list
            for(int i=0;i<s.length();i++){
//                if(s.charAt(i) >65 && s.charAt(i)<91)//using ascii value comparision
                if(Character.isUpperCase(s.charAt(i)))//using character class static funtion isUpperCase.
                {
                    uppercaseChars.add(s.charAt(i));
                }
            }
            System.out.println(uppercaseChars);
        }


        public static void filterDigitsInString(){
            String s = "This is a String consists of CAPITAL and small CAse letters and aslo some digits like 12, 34, 45, 7";


            List<Character> digits = new ArrayList<>();


            // add only the digits into the list
            for(int i=0;i<s.length();i++)
            {
                if(Character.isDigit(s.charAt(i)))
                {
                    digits.add(s.charAt(i));
                }
            }

            System.out.println(digits);
        }


        public static void filterAlphaNumericInString(){
            String s = "This is a String ; ? l CAse le 12, 34, 45, 7";


            List<Character> nonalphanumeric = new ArrayList<>();


            // add only the alpha numeric characters
            for(int i=0; i<s.length();i++)
            {
                if(Character.isLetterOrDigit(s.charAt(i)))
                {
                    nonalphanumeric.add(s.charAt(i));
                }
            }
            System.out.println(nonalphanumeric);
        }


        // split the string based on the delimiter


        // what happens when we split the empty string


        // example for substring


        public static void reverseAString(){
            String s = "normal string";
            StringBuilder sb = new StringBuilder(s);

            // reverse the given string and print
             sb.reverse();
             System.out.println(sb);
        }


        // reverse an array


        public static void reverseAList(){
            List<Integer> l = new ArrayList<>();
            l.add(10);
            l.add(20);
            l.add(30);


            // reverse the given list or collection
            Collections.reverse(l);

            System.out.println(l);
//            System.out.println(l);
        }


        // check a number is prime or not


        // how to iterate the characters of strings


        public static void verifyTwoStringsAreEqual(){
            String s = new String("normal string1");
            String s2 = new String("normal string");
            if(s.equals(s2))
            {
                System.out.println("s and s2 are equal");
            }
            else
            {
                System.out.println("s and s2 are not equal");
            }

            // verify the given string or equal and print true if they are equal else print false
        }


        // compare 2 arrays and tell whether they contain the same elements


        // compare 2 lists and tell whether they contain the same elements


        // verify 2 sets are same or not


        // verify 2 maps are same or not




        class Temp1 {
            int id;
            String description;
            int age;


            public Temp1(int id, String description, int age){
                this.id = id;
                this.description = description;
                this.age = age;
            }


            public int getId() {
                return id;
            }


            public String getDescription() {
                return description;
            }


            public int getAge() {
                return age;
            }


            @Override
            public String toString() {
                return "Temp1 (id=" + id + ", description=" + description + ", age=" + age + " )";
            }
        }
}
