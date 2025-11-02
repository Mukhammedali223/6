import java.util.ArrayList;
import java.util.List;


public class NewsAgency
{
    private List<Subscriber> subs;


    public NewsAgency()
    {
        subs=new ArrayList<>();
    }


    public void register(Subscriber s)
    {
        if (!subs.contains(s))
        {
            subs.add(s);
        }
    }


    public void unregister(Subscriber s)
    {
        subs.remove(s);
    }


    public void publish(Article a)
    {
        System.out.println(" Publishing: "+a.getTitle());
        notifyAllSubs(a);
    }


    private void notifyAllSubs(Article a)
    {
        for (Subscriber s: subs)
        {
            s.update(a);
        }
    }
}