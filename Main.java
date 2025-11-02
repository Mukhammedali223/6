public class Main {
    public static void main(String[] args) {
        NewsAgency ag=new NewsAgency();


        Subscriber s1=new Subscriber("u1", "ali@gmail.com", StrategyFactory.make("email"));
        Subscriber s2=new Subscriber("u2", "+77700000000", StrategyFactory.make("sms"));
        Subscriber s3=new Subscriber("u3", "device:token:777", StrategyFactory.make("push"));




        s1.setDecorator(new ShortDecorator(null));
        s2.setDecorator(new DetailedDecorator(null));

        ag.register(s1);  ag.register(s2);
        ag.register(s3);


        Article a1=new Article("Breaking: Library", "New community library opens downtown with free access to books and events.");
        ag.publish(a1);


        System.out.println("\n Change u3 to email strategy at runtime\n");
        s3.setStrategy(StrategyFactory.make("email"));
        s3.setDecorator(new ShortDecorator(null));


        Article a2=new Article("Sports: Local Win", "City team wins cup in dramatic final after penalty shootout.");
        ag.publish(a2);


        System.out.println("\n Try to load custom strategy by class name \n");
        INotificationStrategy custom=StrategyFactory.make("com.example.CustomStrategy");
        if (custom !=null)
        {
            Subscriber s4=new Subscriber("u4","custom@x",custom);
            ag.register(s4);
            ag.publish(new Article("PluginTest","This is plugin test"));
        }
        else
        {
            System.out.println("[Main] plugin strategy not found, skipping plugin demo.");
        }


        System.out.println("\n Demo finished");
    }
}