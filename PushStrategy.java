public class PushStrategy implements INotificationStrategy
{
    public PushStrategy()
    {
    }


    @Override
    public void send(Subscriber sub,String msg)
    {
        System.out.println("[PUSH] to:"+sub.getContact()+" | "+msg);
    }


    @Override
    public String name()
    {
        return "push";
    }
}