public abstract class MessageDecorator
{
    protected MessageDecorator inner;


    public MessageDecorator(MessageDecorator inner)
    {
        this.inner=inner;
    }


    public abstract String decorate(Article a,String raw);
}