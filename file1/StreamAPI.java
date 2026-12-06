import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Test{
    public void print(String s)
    {
        System.out.println(s);
    }
}
public class StreamAPI {


    public static void main(String[] args)
    {
        //1
        List<Integer> l1= Arrays.asList(1,2,4,3,6,5);
        List<Integer> even=l1.stream().filter(n->n%2==0).collect(Collectors.toList());

        System.out.println(even);

        //2
        Optional<Integer>maxi=l1.stream().max(Integer::compare);
        System.out.println(maxi.get());

        //3
        int sum=l1.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        //4
        List<String>names=Arrays.asList("Alice","Bob","Charlie");
        List<String>uppernames=names.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(uppernames);

        //5
        List<Integer>sortedNumbers=l1.stream().sorted().collect(Collectors.toList());
        System.out.println(sortedNumbers);

        //6
        long count=l1.stream().filter(n->n>5).count();
        System.out.println(count);

        //7
        List<Integer>l2=l1.stream().distinct().collect(Collectors.toList());
        System.out.println(l2);

        //8
        int total=l1.stream().reduce(0,Integer::sum);
        System.out.println(total);

        //9
        Optional<Integer>anyElement=l1.stream().findAny();
        System.out.println(anyElement.get());

        //10
        List<String>fullNames=Arrays.asList("Alice Jhonson","Bob Harris","Charlie Lou");
        List<String>f1=fullNames.stream().map(fullName->fullName.split(" ")[0]).collect(Collectors.toList());
        System.out.println(f1);

        //11
        boolean allPositive=l1.stream().allMatch(n->n>0);
        System.out.println(allPositive);

        //12
        boolean noNegative=l1.stream().noneMatch(n->n<0);
        System.out.println(noNegative);

        //13
        Optional<Integer>first=l1.stream().findFirst();
        System.out.println(first.get());

        //14
        List<List<Integer>>l4=Arrays.asList(Arrays.asList(1,2),Arrays.asList(3,4,5));
        List<Integer>l5=l4.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(l5);

        //15

        //16
        List<Integer>l7=l1.stream().peek(System.out::println).collect(Collectors.toList());

        //17
        List<Integer>limited=l1.stream().limit(2).collect(Collectors.toList());
        System.out.println(limited);

        //18
        List<Integer>skipped=l1.stream().skip(2).collect(Collectors.toList());
        System.out.println(skipped);

        //19
        Set<Integer> s1=l1.stream().collect(Collectors.toSet());
        System.out.println(s1);

        //20
        IntSummaryStatistics statistics=l1.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println(statistics);

        int sum1=l1.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum1);

        int sum2=l1.stream().reduce(0,Integer::sum);
        System.out.println(sum2);

        //Predicates

        Predicate<Integer>isEven=x->x%2==0;
        List<Integer>numbers=Arrays.asList(1,2,3,4,5);

        for(Integer i:numbers)
        {
            if(isEven.test(i))
            {
                System.out.println(i);
            }
        }

        Predicate<String>startsWithLetterV=x->x.toLowerCase().charAt(0)=='v';
        System.out.println(startsWithLetterV.test("Vipul"));

        Predicate<String>endsWithLetterL=x->x.toLowerCase().charAt(x.length()-1)=='l';
        System.out.println(endsWithLetterL.test("Vipul"));

        Predicate<String>and=startsWithLetterV.and(endsWithLetterL);
        System.out.println(and.test("Vipul"));

        Predicate<String>or=startsWithLetterV.or(endsWithLetterL);
        System.out.println(or.test("Vivek"));

        System.out.println(startsWithLetterV.negate().test("Vipul"));


        Predicate<Object>predicate=Predicate.isEqual("Vipul");

        System.out.println(predicate.test("gyeau"));
        System.out.println(predicate.test("Vipul"));

        Function<String,Integer> f2= x->x.length();

        System.out.println(f2.apply("Vipul"));

        Function<String,String>function1=s->s.toUpperCase();
        Function<String,String>function2=s->s.substring(0,3);

        Function<String,String>stringStringFunction=function1.andThen(function2);

        System.out.println(stringStringFunction.apply("Vipul"));

        Function<Integer,Integer>function4=x->2*x;
        Function<Integer,Integer>function5=x->x*x*x;

        System.out.println(function4.andThen(function5).apply(3));
        System.out.println(function5.andThen(function4).apply(3));
        System.out.println(function4.compose(function5).apply(3));

        Function<String,String>identityFunction=Function.identity();
        System.out.println(identityFunction.apply("Vipul"));

        Consumer<String> consumer= s-> System.out.println(s);
        consumer.accept("Vipul");

        Consumer<List<Integer>>listConsumer1=li->{
            for(Integer i:li)
            {
                System.out.println(i+100);
            }
        };
        listConsumer1.accept(Arrays.asList(1,2,3,4));

        Consumer<List<Integer>>listConsumer2=li->{
            for(Integer i:li)
            {
                System.out.println(i);
            }
        };

        listConsumer2.andThen(listConsumer1).accept(Arrays.asList(1,2,3,4,5));

        Supplier<Integer>supplier=()->1;
        System.out.println(supplier.get());

        Supplier<Integer>supplier1=()->2;
        System.out.println(supplier1.get());


        Consumer<List<Integer>>Listconsumer4=li->{
            for (Integer i:li)
            {
                System.out.println(i);
            }
        };

        Listconsumer4.accept(Arrays.asList(1,2,3,4,5));

        Consumer<List<Integer>>ListConsumer5=li->{
            for(Integer i:li)
            {
                System.out.println(i+100);
            }
        };

        ListConsumer5.accept(Arrays.asList(1,2,3,4,5));


        Predicate<Integer>predicate2=x->x%2==0;
        Function<Integer,Integer>function=x->x*x;
        Consumer<Integer>consumer2=x-> System.out.println(x);
        Supplier<Integer>supplier4=()->100;

        if(predicate2.test(supplier4.get()))
        {
            consumer2.accept(function.apply(supplier4.get()));
        }

        BiPredicate<Integer,Integer> biPredicate=(x, y)->x%2==0 && y%2==0;
        System.out.println(biPredicate.test(2,4));

        BiPredicate<String,Integer>biPredicate1=(str,x)->str.length()==x;
        System.out.println(biPredicate1.test("Vipul",5));

        BiFunction<String,String,Integer>biFunction=(x,y)->x.length()+y.length();
        System.out.println(biFunction.apply("Hi","Hello"));

        BiConsumer<Integer,Integer>biConsumer=(x,y)->{
            System.out.println(x+y);
        };

        biConsumer.accept(2,5);

        Supplier<Integer>supplier5=()->1;
        System.out.println(supplier5.get());

        UnaryOperator<Integer>up=x->x*x;
        System.out.println(up.apply(5));

        BinaryOperator<String>bi=(str1,str2)->str1+str2;

        System.out.println(bi.apply("Hello","World"));

        List<String> students=Arrays.asList("Alice","Bob","Charlie");
        Test test=new Test();
        students.forEach(test::print);

        String[] array={"apple","banana","cherry"};

        Stream<String> stream=Arrays.stream(array);
        System.out.println(stream.toList());

        Stream<Integer>limit=Stream.iterate(0,n->n+1).limit(100);
        System.out.println(limit.toList());

        Stream<Double>limit1=Stream.generate(()->Math.random()*100).limit(5);
        System.out.println(limit1.toList());


        List<Integer>list=Arrays.asList(1,2,3,4,5,6,7,4,3,4322,9,0,5,44,23,433,0,1,2);

        List<Integer>filteredResult=list.stream().filter(x->x%2==0).map(x->x/2).distinct().sorted((a,b)->(b-a)).
                limit(4).skip(1).collect(Collectors.toList());

        System.out.println(filteredResult);

        Integer integer=Stream.iterate(0,x->x+1).limit(101).map(x->x/20).distinct().peek(System.out::println).max((a,b)->a-b).get();

        System.out.println(integer);

        Integer integer1=Stream.iterate(0,x->x+1).limit(101).map(x->x/20).distinct().peek(System.out::println).max((a,b)->b-a).get();
        System.out.println(integer1);

        System.out.println(integer1);

        Long integer4=Stream.iterate(0,x->x+1).limit(101).map(x->x/20).distinct().count();
        System.out.println(integer4);

        List<Integer>list2=Arrays.asList(1,2,3,3,4,5,5);
        list2.parallelStream();
        System.out.println(list2);
    }
}
