package ie.atu.productv4;

//Child of product
public class Music extends Product
{
    //declaring variables
    private String artist;
    private String label;

    //Default constructor
    public Music() {
        super();
        artist = "";
        label = "";
        count++;
    }

    //setters and getters
    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    //tostring to make it look nicer and easier to read
    @Override
    public String toString() {
        return super.toString() + " by " + artist + "\n" + "Part of the " + label;
    }
}
