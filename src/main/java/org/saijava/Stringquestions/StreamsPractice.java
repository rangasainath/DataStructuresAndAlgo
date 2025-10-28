package org.saijava.Stringquestions;

import java.math.MathContext;
import java.util.*;
import java.util.stream.Collectors;
//import java.util.stream.Gatherer;
import java.util.stream.Stream;

import static java.lang.Math.random;


public class StreamsPractice
{

    public static void main(String[] args)
        {
//            sumOfNumbersInStream();
//            generateFirst5NumbersUsingStreamIterate();
//            generateSameValue10TimesUsingStream();
//            generateTenRandomNumbersUsingStreamsAndMathClass();
//            groupStringsBasedOnLength();
//            partitionListInto2GroupsBasedOnPredicate();
//            createLetterCounterFromString();
//            countTheEvenNumberOfElementsInStream();
//            skipFirstThreeElementsInGivenListOfNumberAndPrintUsingStreams();
//            printOnlyFirstFiveElementsFromStream();
//            sumOfSquaresOfEvenNumbers();
//            sortElementsInListUsingStreams();
//            mergeTwoStreams();
//            mergeTwoListIntoSingleSortedList();
//            generateFirst5NumbersUsingStreamIterate();
//            generateSameValue10TimesUsingStream();
//            generateRandomNumberUsingMathClassStaticFunctions();
//            generateTenRandomNumbersUsingStreamsAndMathClass();
//            partitionListInto2GroupsBasedOnPredicate();
//              groupStringsBasedOnLength();
//            createLetterCounterFromString();
            usecomparable();
        }



        public static  void usecomparable()
        {
            List<List<Integer>> ls = new ArrayList<List<Integer>>();
            List<Integer> list = new ArrayList<Integer>();
            list.add(3);
            list.add(4);
            list.add(5);
            List<Integer> list2 = new ArrayList<Integer>();
            list2.add(4);
            list2.add(5);
            list2.add(6);
            list2.add(7);
            ls.add(list2);
            ls.add(list);
            System.out.println(ls);
            ls.sort((a,b)->a.size()-b.size());
            System.out.println(ls);
        }
        public static void squareListOfNumbersUsingStream()       {
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);


            // convert given list of integers by squaring them into square of numbers.

            //using for loop.
            for(int i=0;i< numbers.size();i++)
            {
                numbers.set(i,numbers.get(i)*numbers.get(i));
            }
            //using streams
             numbers.stream().map(number->number*number);
            numbers.stream().map(number->number*number);

              // printing elements.
                System.out.println(numbers);
            // expecting out put is 1, 4, 9, 16, 25
        }


        public static void maximumNumberInListOfNumbersUsingStream(){
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
            // print the maximum value present in the list// .
            numbers.stream().max(Comparator.naturalOrder());
            // use stream api functions

        }


        public static void minimumNumberInListOfNumbersUsingStream(){
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
            numbers.stream().min(Comparator.naturalOrder());

            // print the minimum value present in the list
            // use stream api functions


        }


        public static void sumOfNumbersInStream(){
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//            Comparator extComparator;
            int currsum=0;

             numbers.stream().mapToInt(x->x).sum();
             numbers.stream().reduce(0,(a,b)->a+b);
             numbers.stream().reduce(Integer::sum);
//             numbers.sort();
            // print the sum of integers for the given numbers
            // use stream functions to achieve it.
        }


        public static void lengthOfLongestStringInArray(){
            List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eva");
            int lengthsubstr =0;
            names.stream().map((s)->{
                return s.length();
            }).max(Comparator.naturalOrder());
            // print the length of the largest string
            // for the given list of strings
            // use stream functions to achieve them
        }


        public static void countTheNumberOfElementsInStream(){
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
            numbers.stream().count();
             System.out.println(numbers.stream().count());
            // print the count of elements
            // use stream functions to achieve it
        }


        public static void countTheEvenNumberOfElementsInStream(){
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//           numbers.stream().filter(s->s%2==0).count();
           System.out.println(numbers.stream().filter(i->i%2==0).count());
            // print the count of even number of elements
            // use stream functions to achieve it
        }


        public static void removeDuplicatesFromListOfNumbersUsingStream(){
            List<Integer>  numbers = Arrays.asList(1, 1, 1, 4, 2, 2, 6, 7,7, 3, 8, 4);
//          numbers.stream().distinct();
            numbers.stream().distinct();
            // remove duplicate for the given list of numbers
            // use stream functions to achieve it
        }

        public static void printOnlyFirstFiveElementsFromStream(){
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//            System.out.println(numbers.stream().limit(5));
            System.out.println(numbers.stream().limit(5));
            // use stream functions to print the
            // first five elements
        }


        public static void skipFirstThreeElementsInGivenListOfNumberAndPrintUsingStreams(){
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//            System.out.println(numbers.stream().skip(3));
//            numbers.stream().skip(3).limit(3);
             numbers.stream().skip(3);
             numbers.stream().skip(3).limit(5);

            // use stream functions to print the
            // skip 3 elements and print the remaining data
        }


        public static void sumOfSquaresOfEvenNumbers(){
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
           System.out.println(numbers.stream().filter(s->s%2==0).reduce(0,(a,b)->a+b));
            System.out.println(numbers.stream().filter(i->i%2==0).map((i)->{
                return i*i;}).reduce((a,b)->a+b));
            // print the total sum of squares of the even
            // numbers given in the list
            // use stream functions to achieve them
        }


        public static void sortElementsInListUsingStreams(){
            List<Integer> numbers = Arrays.asList(2, 7, 1, 5, 3, 8, 4, 6, 10, 9);
            numbers.stream().sorted();
            System.out.println(numbers.stream().sorted());

            // sort the list elements and print
            // using the stream functions
        }


        public static void mergeTwoStreams(){
            var stream1 = Arrays.asList(1, 2, 3, 4).stream();


            var stream2 = Arrays.asList(5, 6, 7, 8).stream();
            // merge 2 given streams and print the result
//            Stream<Integer> resultstream = Stream.concat(stream1, stream2);
            Stream<Integer> resultstream = Stream.concat(stream1,stream2);
            System.out.println("this is from mergertwostreams");
            resultstream.forEach((item)->System.out.println(item));

        }


        public static void mergeTwoListIntoSingleSortedList(){


            List<Integer> list1 = Arrays.asList(1, 3, 5, 7, 9);
            List<Integer> list2 = Arrays.asList(2, 4, 6, 8, 10);


            // given 2 list print the sorted combined result
            // for the given data
            // use streams to achieve them
//             Stream stream1=list1.stream();
//             Stream stream2 =list2.stream();

//             Stream<Integer> concatinatedstream = Stream.concat(stream1,stream2).sorted();
            Stream stream1 = list1.stream();
            Stream stream2 = list2.stream();
            Stream concatenatedstream = Stream.concat(stream1,stream2).sorted();
            System.out.println("this is from mergetwostream into sorted list");
            concatenatedstream.forEach((item)->System.out.println(item));
            // expected output is  1, 2, 3, 4, 5, 6, 7, 8, 9, 10
        }


        public static void generateFirst5NumbersUsingStreamIterate(){
            // print 1 to 5 numbers using stream iterate
             Stream<Integer> generatedstream = Stream.iterate(1, i-> i<=5 , i->i+1);
             Stream<Integer> newstream = Stream.iterate(1,i->i<=5,i->i+1);
             System.out.println(generatedstream.toList());
             newstream.forEach(item->System.out.println(item));
        }


        public static void generateSameValue10TimesUsingStream(){
            String s = "use this string";
            // use stream and generate 10 times the same string
            // and print it
//            Stream<String> stringstream = Stream.generate(()->s).limit(10);
//            System.out.println(stringstream.toList());
            Stream<String> stream = Stream.generate(()->s).limit(10);
            stream.forEach(item->System.out.println(item));
        }


        public static void generateRandomNumberUsingMathClassStaticFunctions(){
            // generate a random number between 1 and 1000
            // and print the value

//            System.out.println(Math.random());
            System.out.println(Math.random());
        }


        public static void generateTenRandomNumbersUsingStreamsAndMathClass(){


            // generating random numbers between 1 and 1000
            // and generate exactly 10 numbers and print them
            // use streams functions to achieve it
//            System.out.println(random()*(10-0+1+1));
//            System.out.println(Stream.generate((i)->{i+1}).limit(10));
//            Stream<Integer> s = Stream.generate(()->(int)(Math.random()*10000)).limit(10);
              Stream<Integer> s = Stream.generate(()->(int)(Math.random()*10000)).limit(10);
              s.forEach(item->System.out.println());
//            System.out.println(Math.random());

        }


        public static void kthSmallestElementInArray(){
            int[] array = {4, 2, 7, 1, 5, 3, 6};
            int k = 3; // Find the 3rd smallest element





            // find 3rd smallest number from the given array
            // use stream function to achieve it
            Arrays.sort(array);
            System.out.println(array[2]);


        }


        public static void collectTheStreamIntoSet(){
            Stream<Integer> s = Stream.of(1, 2, 1, 2, 4, 5, 4, 3);

            // collect the given stream into the set
            // and print the set
//            s.collect(Collectors.toUnmodifiableSet());
            s.collect(Collectors.toSet());

        }


        public static void collectTheStreamIntoList(){
            Stream<Integer> s = Stream.of(1, 2, 1, 2, 4, 5, 4, 3);

            // collect the given stream into the list
            // and print the list
//            s.collect(Collectors.toList());
            s.collect(Collectors.toList());
        }


   

        // the below are a little bit complicated ones


        public static void partitionListInto2GroupsBasedOnPredicate(){
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);


            // given the data use that and partition
            // the data into saparate 2 list one for even numbers
            // one for odd numbers


            // HINT:
            //
            // use Collectors.partitioningBy()
//            var en=numbers.stream().collect(Collectors.partitioningBy(n-> n%2 ==0));
//           System.out.println(en);
            var en = numbers.stream().collect(Collectors.partitioningBy(n->n%2==0));
            System.out.println(en);
            // expected out put
            // for even numbers list:  2, 4, 6, 8
            // for odd numbers list: 1, 3, 5, 7, 9
        }


        public static void groupStringsBasedOnLength(){
            List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
             System.out.println(words.stream().collect(Collectors.groupingBy((ele)->ele.length())));



//            var collect =words.stream().collect(Collectors.groupingBy((ele)->ele.length()));
//            System.out.println(collect);
            // group the strings based on their length
            // use streams to achive it




            // HINT:
            //
            // Collectors.groupingBy()  will help to achieve it
        }


        public static void createLetterCounterFromString()
        {
            String s = "afjoejfa;oefoafgjpaefpjaopakefhaoefjajejfoajpfepajhrg;gj3pqjgncn";


            // print the character counts
            // use stream functions to achive it


            // sample expected out put
            // a 10
            // f 5
            // j 3
            var chararray = s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy((ele)->ele));
            System.out.println(chararray);
            HashMap<Character,Integer> map = new HashMap<Character,Integer>();
            chararray.forEach((ele,elelist)->{
                map.put(ele,elelist.size());
            });
//            chararray.forEach((ele,elelist)->{map.put(ele,elelist.size());});
//           var  chararray = s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy((ele)->ele));
//           HashMap<Character,Integer> map = new HashMap<Character,Integer>();
//           chararray.forEach((ele,elelist)->{
//               map.put(ele,elelist.size());
//           });
           System.out.println(map);
        }

}


