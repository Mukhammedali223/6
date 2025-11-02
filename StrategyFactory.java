public class StrategyFactory
{
    public static INotificationStrategy make(String key)
    {
        if (key==null) return null;
        key=key.toLowerCase();
        switch (key)
        {
            case "email":
                return new EmailStrategy();
            case "sms":
                return new SmsStrategy();
            case "push":
                return new PushStrategy();
            default:
                try
                {
                    Class<?> c=Class.forName(key);
                    Object o=c.getDeclaredConstructor().newInstance();
                    if (o instanceof INotificationStrategy)
                    {
                        return (INotificationStrategy)o;
                    }
                }
                catch (Exception e)
                {
                    System.out.println("[Factory] unknown strategy:'"+key+"'\n");
                }
                return null;
        }
    }
}