import java.util.Objects;

public class Subscriber {

    private String mId;
    private String contact;
    private INotificationStrategy svc;
    private MessageDecorator deco;

    public Subscriber(String id, String contact, INotificationStrategy svc) {
        this.mId=id;
        this.contact=contact;
        this.svc=svc;
        this.deco=null;
    }

    public String getId() {
        return mId;
    }

    public String getContact() {
        return contact;
    }

    public void setStrategy(INotificationStrategy s) {
        this.svc=s;
    }

    public void setDecorator(MessageDecorator d) {
        this.deco=d;
    }

    public void update(Article a) {
        String raw=a.toString();
        String msg=raw;
        if (deco !=null) {
            msg=deco.decorate(a, raw);
        }

        if (svc !=null) {
            svc.send(this, msg);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o ==this) return true;
        if (!(o instanceof Subscriber)) return false;
        Subscriber s= (Subscriber) o;
        return Objects.equals(s.mId, mId);
    }

    @Override
    public int hashCode() {
        return mId !=null ? mId.hashCode() : 0;
    }
}