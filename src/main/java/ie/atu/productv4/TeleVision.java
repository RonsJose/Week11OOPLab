package ie.atu.productv4;
//Child of product
public class TeleVision extends Product {
    //declaring variables
    private String screensize;
    private String producer;

    //default constructor
    public TeleVision() {
        super();
        screensize = "";
        producer = "";
        count++;
    }

    //setters and getters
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

    //tostring to make it look nice
    @Override
    public String toString() {
        return super.toString() + " by " + producer + "\n" + "Screen size is " + screensize;
    }
}
