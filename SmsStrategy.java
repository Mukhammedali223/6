public class SmsStrategy implements INotificationStrategy
{
    public SmsStrategy()
    {
    }


    @Override
    public void send(Subscriber sub,String msg)
    {
        System.out.println("[SMS] to:"+sub.getContact()+" | "+msg);
    }


    @Override
    public String name()
    {
        return "sms";
    }
}