public class ThreadMain1 {

    public static void main(String[] args)
    {
        World1 world1=new World1();
        Thread t1=new Thread(world1);
        t1.start();
    }
}
