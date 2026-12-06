import java.util.*;

class Aa{

    public String reverseString(String s)
    {

        char[] chars=s.toCharArray();
        int i=0;
        int j=chars.length-1;
        while (i<j)
        {
            char temp=chars[i];
            chars[i]=chars[j];
            chars[j]=temp;
            i++;
            j--;
        }

        return new String(chars);
    }

    public void swapNumber(int a,int b)
    {
        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println("value of a and b after swap"+" "+a+" "+b);
    }

    public Map<String,Integer> countWords(String s)
    {
        Map<String,Integer> mpp=new HashMap<>();
        String[] words=s.split("\\s+");

        for(String s1:words)
        {
            mpp.put(s1,mpp.getOrDefault(s1,0)+1);
        }

        return mpp;
    }

    public void iterateHashMap(Map<String,Integer>hm)
    {
        for(Map.Entry<String,Integer>hm1:hm.entrySet())
        {
            System.out.println(hm1.getKey()+" ->  "+hm1.getValue());
        }

        Iterator<Map.Entry<String,Integer>>iterator=hm.entrySet().iterator();

        while (iterator.hasNext())
        {
           Map.Entry<String,Integer> hm1=iterator.next();
            System.out.println(hm1.getKey()+" ->  "+hm1.getValue());
        }
    }

    public boolean checkPrime(int n)
    {
        if(n<=1)
        {
            return false;
        }
        else {
            for (int i=2;i<=Math.sqrt(n);i++)
            {
                if(n%i==0)
                {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean pallindromeCheck(String s)
    {
        int left=0;
        int right=s.length()-1;

        while (left<right)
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

    public int fibonnaciFind(int a)
    {
        if(a<=1)
        {
            return a;
        }

        return fibonnaciFind(a-1)+fibonnaciFind(a-2);
    }

    public void iterateList(List<Integer> l)
    {
        for (int i=0;i<l.size();i++)
        {
            System.out.println(l.get(i));
        }

        for(Integer i:l)
        {
            System.out.println(i);
        }

        int i=0;
        while (i<l.size())
        {
            System.out.println(l.get(i));
            i++;
        }

    }

    public void findDuplicates(String s)
    {
        Map<Character,Integer>hm=new HashMap<>();
        char[] s1=s.toCharArray();

        for(char c:s1)
        {
            hm.put(c,hm.getOrDefault(c,0)+1);
        }

        for(Map.Entry<Character,Integer>hm1: hm.entrySet())
        {
            if(hm1.getValue()>1) {
                System.out.println("Key and value " + hm1.getKey() + " " + hm1.getValue());
            }
        }
    }

    public int findSecondHighestNumber(List<Integer> arr)
    {
        int highest=Integer.MIN_VALUE;
        int secondHighest=Integer.MIN_VALUE;

        for(int i=0;i<arr.size();i++)
        {
            if(arr.get(i)>highest)
            {
                secondHighest=highest;
                highest=arr.get(i);
            }
            else if(arr.get(i)>secondHighest && arr.get(i)<highest)
            {
                secondHighest= arr.get(i);
            }
        }

      return secondHighest;
    }

    public boolean checkArmstrongNumber(int n)
    {

        int digits=String.valueOf(n).length();
        int sum=0;
        int original=n;

        while(n>0)
        {
            int digit=n%10;
            sum+=Math.pow(digit,digits);
            n=n/10;
        }

        if(sum==original)
        {
            return true;
        }

        return false;
    }

    public String removeWhiteSpaces(String s)
    {
        StringBuilder ans=new StringBuilder();
        for (int i=0;i<s.length();i++)
        {
            if(s.charAt(i)!=' ')
            {
                ans.append(s.charAt(i));
            }
        }

        return ans.toString();
    }

    public int[] twoSum(List<Integer> arr1,int target)
    {
        Map<Integer,Integer>mpp=new HashMap<>();

        for(int i=0;i<arr1.size();i++)
        {
            int complement=target-arr1.get(i);
            if(mpp.containsKey(complement))
            {
                return new int[]{mpp.get(complement),i};
            }

            mpp.put(arr1.get(i),i);
        }

        throw new IllegalArgumentException("No two sum solution");
    }

    public String sortAndConcatenate(String s)
    {
        String[] s1=s.split(",");
        Arrays.sort(s1);
        return String.join("",s1);
    }

    public int checkLength(int[] num1,int val)
    {
        int i=0;

        for(int j=0;j<num1.length;j++)
        {
            if(num1[j]!=val)
            {
                num1[i]=num1[j];
                i++;
            }
        }

        return i;
    }

    public int repeatedAdd(int num)
    {
        while(num>=10)
        {
            int sum=0;
            while(num>0)
            {
                sum+=num%10;
                num=num/10;
            }
            num=sum;
        }

        return num;
    }

    public boolean checkPoweroftwo(int n)
    {
        return  (n>0)&&(n & (n-1))==0;
    }


    public void movezeroes(int[] arr)
    {
        int insertPos=0;

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=0)
            {
                arr[insertPos++]=arr[i];
            }
        }

        while(insertPos<arr.length)
        {
            arr[insertPos]=0;
            insertPos++;
        }
    }


}

public class Most_Asked1 {

    public static void main(String[] args)
    {
        Aa obj=new Aa();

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
        Map<String,Integer> hm=obj.countWords(s1);
        //System.out.println(hm);


        //Q4
        //obj.iterateHashMap(hm);

        //Q5
        int n=36;
        boolean ans1=obj.checkPrime(n);
        //System.out.println(ans1);

        //Q6
        String s2="abcba";
        //System.out.println(obj.pallindromeCheck(s2));

        //Q7
        int n1=10;
        int ans2=obj.fibonnaciFind(n1);
        //System.out.println(ans2);

        //Q8
        List<Integer> arrayList=List.of(1,2,3,4,5);
        //obj.iterateList(arrayList);

        //Q9
        String s5="aabb1";
        //obj.findDuplicates(s5);

        //Q10
        List<Integer> list2=List.of(5,4,3,7,1);
        int ans5=obj.findSecondHighestNumber(list2);
        //System.out.println(ans5);

        //Q11
        int armstrong=153;
        //System.out.println(obj.checkArmstrongNumber(armstrong));

        //Q12
        String s7="Hello There";
        //String ans7=obj.removeWhiteSpaces(s7);
        //System.out.println(ans7);

        //Q13
        List<Integer> list4=List.of(5,4,5,7,5);
        int target=9;
        int[] indices=obj.twoSum(list4,target);
        //System.out.println("indices value "+indices[0]+" "+indices[1]);

        //Q14
        String s20="Hello,I,am";
        //System.out.println(obj.sortAndConcatenate(s20));


        //Q16
        int[] nums={1,5,7,0,2};
        int n2=obj.checkLength(nums,2);
        //System.out.println(n2);

        //Q22
        int num=25;
        int ans7=obj.repeatedAdd(num);
        //System.out.println(ans7);

        //Q23
        int d=4;
        //System.out.println(obj.checkPoweroftwo(d));

        //Q24
        List<Integer> list5=List.of(5,0,7,0,5);
        int[] arr={5,0,7,0,5};
        obj.movezeroes(arr);
        System.out.println(Arrays.toString(arr));
    }
}
