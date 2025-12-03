package ie.atu.productv4;

public class TeleVision extends Product {
    private String screensize;
    private String producer;

    public TeleVision() {
        super();
        screensize = "";
        producer = "";
        count++;
    }
    public void setScreensize(String screensize) {
        this.screensize = screensize;
    }

    public String getScreensize() {
        return screensize;
    }

    public void setProducer(String producer) {
        this.producer = producer;
    }

    public String getProducer() {
        return producer;
    }

    @Override
    public String toString() {
        return super.toString() + " by " + producer + "\n" + "Screen size is " + screensize;
    }
}
