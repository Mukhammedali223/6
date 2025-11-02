public class EmailStrategy implements INotificationStrategy
{
    public EmailStrategy()
    {
    }


    @Override
    public void send(Subscriber sub,String msg)
    {
        System.out.println("[EMAIL] to:"+sub.getContact()+" | "+msg);
    }


    @Override
    public String name()
    {
        return "email";
    }
}