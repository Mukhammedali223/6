public class ShortDecorator extends MessageDecorator
{
    public ShortDecorator(MessageDecorator inner)
    {
        super(inner);
    }


    @Override
    public String decorate(Article a,String raw)
    {
        String base=raw;
        if (inner!=null)
        {
            base=inner.decorate(a,raw);
        }
        String cut=a.getContent();
        int n=Math.min(30,cut.length());
        return a.getTitle()+" | "+cut.substring(0,n)+(cut.length()>n?"...":"")+" [short]";
    }
}