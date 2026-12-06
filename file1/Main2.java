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
    }
}
