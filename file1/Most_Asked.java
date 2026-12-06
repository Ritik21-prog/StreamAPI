import java.util.*;

class A{

    public String reverseString(String s)
    {
        char[] c=s.toCharArray();
        int left=0;
        int right=c.length-1;

        while (left<right)
        {
            char temp=c[left];
            c[left]=c[right];
            c[right]=temp;
            left++;
            right--;
        }

        return new String(c);
    }

    public void swapNumber(int a,int b)
    {
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("value of a and b is:-"+a+" "+b);
    }

    public Map<String,Integer> countWords(String input)
    {
        Map<String,Integer>hm=new HashMap<>();
        String[] words=input.split("\\s+");

        for(int i=0;i< words.length;i++)
        {
            hm.put(words[i],hm.getOrDefault(words[i],0)+1);
        }


        return hm;

    }

    public void iterateHashMap(Map<String,Integer> hm)
    {
        for(Map.Entry<String,Integer>hm1:hm.entrySet())
        {
            System.out.println(hm1.getKey()+" "+hm1.getValue());
        }

        Iterator<Map.Entry<String,Integer>>iterator=hm.entrySet().iterator();
        while (iterator.hasNext())
        {
            Map.Entry<String,Integer>hm2=iterator.next();
            System.out.println(hm2.getKey()+"  "+hm2.getValue());
        }
    }

    public boolean pallindromeCheck(String s)
    {
        int left=0;
        int right=s.length()-1;

        while(left<right)
        {
            if(s.charAt(left)!=s.charAt(right))
            {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public int fibonnaciFind(int n)
    {
        if(n<=1)
        {
            return n;
        }

        return fibonnaciFind(n-1)+fibonnaciFind(n-2);
    }

    public void iterateList(List<Integer> arr)
    {
        for(int i=0;i<arr.size();i++)
        {
            System.out.println(arr.get(i));
        }

        int j=0;
        while(j<arr.size())
        {
            System.out.println(arr.get(j));
            j++;
        }

        for (int item:arr)
        {
            System.out.println(item);
        }
    }

    public void findDuplicates(String s)
    {
        Map<Character,Integer>hm=new HashMap<>();

        for(char c:s.toCharArray())
        {
            hm.put(c,hm.getOrDefault(c,0)+1);
        }

        for(Map.Entry<Character,Integer>hm1: hm.entrySet())
        {
            if (hm1.getValue()>1) {
                System.out.println("value of key " + hm1.getKey() + " value of value " + hm1.getValue());
            }
        }
    }

    public int findSecondHighestNumber(List<Integer> arr)
    {
        int highest=Integer.MIN_VALUE;
        int secondHighest=Integer.MIN_VALUE;

        for(int a:arr)
        {
            if(a>highest && a>secondHighest)
            {
                secondHighest=highest;
                highest=a;
            } else if (a>secondHighest && a!=highest) {
                secondHighest=a;
            }
        }

        return secondHighest;
    }

    public boolean checkArmstrongNumber(int armstrong)
    {
        int sum=0;
        int original=armstrong;

        int digit=0;
        int digits=String.valueOf(armstrong).length();

        while(armstrong>0)
        {
            digit=armstrong%10;
            sum+=Math.pow(digit,digits);
            armstrong=armstrong/10;
        }

        return sum==original;
    }


    public String removeWhiteSpaces(String s1)
    {
        StringBuilder result=new StringBuilder();
        for(int i=0;i<s1.length();i++)
        {
            if(s1.charAt(i)!=' ')
            {
                result.append(s1.charAt(i));
            }
        }
        return result.toString();
    }

    public int[] twoSum(List<Integer> list1,int target)
    {
        Map<Integer,Integer>mpp1=new HashMap<>();

        for(int i=0;i<list1.size();i++)
        {
            int complement=target-list1.get(i);
            if(mpp1.containsKey(complement))
            {
                return new int[]{mpp1.get(complement),i};
            }
            mpp1.put(list1.get(i),i);
        }

        return new int[]{};
    }

    public String sortAndConcatenate(String s25)
    {
        String[] arr=s25.split(",");
        Arrays.sort(arr);
        return String.join("",arr);
    }

    public boolean checkPoweroftwo(int a)
    {
        return (a>0) && ((a & a-1) ==0);
    }

    public void movezeroes(int[] arr1)
    {
        int insertPos=0;
        for(int num:arr1)
        {
            if(num!=0)
            {
                arr1[insertPos++]=num;
            }
        }

        while (insertPos<arr1.length)
        {
            arr1[insertPos++]=0;
        }

        System.out.println(Arrays.toString(arr1));
    }


}


public class Most_Asked {

    public static void main(String []args)
    {
        A obj=new A();


        //Q1

        String s="abcd";

        String ans=obj.reverseString(s);
        //System.out.println(ans);

        //Q2
        int a=5;
        int b=10;
        //obj.swapNumber(a,b);


       //Q3
        String s1="Hello I Hello From";
        //System.out.println(obj.countWords(s1));
        Map<String,Integer>hm=obj.countWords(s1);
        //System.out.println(hm);


        //Q4
        //obj.iterateHashMap(hm);

        //Q6
        String s2="abcba";
        //System.out.println(obj.pallindromeCheck(s2));

        //Q7
        int n=10;
        int ans1=obj.fibonnaciFind(n);
        //System.out.println(ans1);

        //Q8
        List<Integer> arrayList=List.of(1,2,3,4,5);
        //Qobj.iterateList(arrayList);

        //Q9
        String s5="aabb1";
        //Qobj.findDuplicates(s5);

        //Q10
        List<Integer> list2=List.of(5,4,3,7,1);
        int ans2=obj.findSecondHighestNumber(list2);
        //System.out.println(ans2);

        //Q11
        int armstrong=153;
        //System.out.println(obj.checkArmstrongNumber(armstrong));

        //Q12
        String s7="Hello There";
        String ans5=obj.removeWhiteSpaces(s7);
        //System.out.println(ans5);

        //Q13
        List<Integer> list4=List.of(5,4,5,7,5);
        int target=9;
        int[] indices=obj.twoSum(list4,target);
        //System.out.println("indices value "+indices[0]+" "+indices[1]);

        //Q14
        String s20="Hello,I,am";
        //System.out.println(obj.sortAndConcatenate(s20));

        //Q23
        int d=4;
        //System.out.println(obj.checkPoweroftwo(d));

        //Q24
        //List<Integer> list5=List.of(5,0,7,0,5);
        int[] arr={5,0,7,0,5};
        obj.movezeroes(arr);








    }
}

