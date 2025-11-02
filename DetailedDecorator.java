public class DetailedDecorator extends MessageDecorator
{
    public DetailedDecorator(MessageDecorator inner)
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
        StringBuilder sb=new StringBuilder();
        sb.append("Title: ").append(a.getTitle()).append("\n");
        sb.append("When: ").append(a.getTs()).append("\n");
        sb.append("Content: ").append(a.getContent());
        sb.append("\n[details]");
        return sb.toString();
    }
}