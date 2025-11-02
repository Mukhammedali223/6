public class Article
{
    private String title;
    private String content;
    private long mTs;


    public Article(String title,String content)
    {
        this.title=title;
        this.content=content;
        this.mTs=System.currentTimeMillis();
    }


    public String getTitle()
    {
        return title;
    }


    public String getContent()
    {
        return content;
    }


    public long getTs()
    {
        return mTs;
    }


    public String toString()
    {
        String s=content;
        int n=Math.min(40,s.length());
        return title+" - "+s.substring(0,n)+(s.length()>n?"...":"");
    }
}