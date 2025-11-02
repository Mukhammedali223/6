public interface INotificationStrategy
{
    void send(Subscriber sub,String msg);
    String name();
}