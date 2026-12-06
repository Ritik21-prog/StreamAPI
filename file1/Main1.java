public class Main1{

    public static void main(String[] args)
    {
        Car car=new Car() {
            @Override
            public int getPrice() {
                return 100000;
            }

            @Override
            public String getName() {
                return "Honda City";
            }
        };

        System.out.println(car.getName());
        System.out.println(car.getPrice());

        System.out.println("Hello1");
        System.out.println("Hello2");

        System.out.println("Changes by US Team1");
        System.out.println("Changes by US Team2");

        System.out.println("Changes made by Indian Team1 in branch Develop");
        System.out.println("Changes made by Indian Team2 in branch Develop");
        
    }
}
