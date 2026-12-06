public class Main2 {
    public static void main(String[] args)
    {
        Runnable runnable=()->{
            for (int i=0;i<10;i++)
            {
                System.out.println("Hello "+i);
            }
        };

        Thread t1=new Thread(runnable);
        t1.run();


        System.out.println("Changes made by US Team1 in branch Develop");
        System.out.println("Changes made by US Team2 in branch Develop");
    }
}
