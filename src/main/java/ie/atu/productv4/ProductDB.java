package ie.atu.productv4;

public class ProductDB {
    public static Product getProduct(String productCode) {
        // In a more realistic application, this code would
        // get the data for the product from a file or datamyBookase
        // For now, this code just uses if/else statements
        // to return the correct product data


        Product myProduct = null;

        if (productCode.equalsIgnoreCase("java")) {
            myProduct = new Book(); // New instance
            Book myBook = (Book) myProduct; // Casting book object with product object
            myBook.setCode(productCode);
            myBook.setDescription("ATU Java Programming");
            myBook.setPrice(57.50);
            myBook.setAuthor("Joe Brown");
        } else if (productCode.equalsIgnoreCase("jsp")) {
            myProduct = new Book();
            Book myBook = (Book) myProduct;
            myBook.setCode(productCode);
            myBook.setDescription("Java Servlets and JSP");
            myBook.setPrice(57.50);
            myBook.setAuthor("Mike White");
        } else if (productCode.equalsIgnoreCase("mysql")) {
            myProduct = new Book();
            Book myBook = (Book) myProduct;
            myBook.setCode(productCode);
            myBook.setDescription("Lennon's MySQL");
            myBook.setPrice(54.50);
            myBook.setAuthor("Jim Lennon");
        }else if (productCode.equalsIgnoreCase("studios")) {
            myProduct = new Software(); //New instance
            Software mySoftware = (Software) myProduct; // Casting product object onto software object
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Visual Studios");
            mySoftware.setPrice(57.50);
            mySoftware.setVersion("Microsoft 1.1");
        } else if (productCode.equalsIgnoreCase("eclipse")) {
            myProduct= new Software();
            Software mySoftware = (Software) myProduct;
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Build Java apps");
            mySoftware.setPrice(57.50);
            mySoftware.setVersion("Eclipse Neon");
        } else if (productCode.equalsIgnoreCase("oracle")) {
            myProduct = new Software();
            Software mySoftware = (Software) myProduct;
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Latest MySQL");
            mySoftware.setPrice(54.50);
            mySoftware.setVersion("Oracle 3.0");
        } else if (productCode.equalsIgnoreCase("pink")) {
            myProduct = new Music(); //creating a new instance
            Music myMusic = (Music) myProduct; // Casting product object onto music object
            myMusic.setCode(productCode);
            myMusic.setDescription("Wish you were here");
            myMusic.setPrice(8.00);
            myMusic.setArtist("Pink Floyd");
            myMusic.setLabel("Columbia group");
        }
        else if (productCode.equalsIgnoreCase("kdl43")) {
            myProduct = new TeleVision(); // Creating a new instance
            TeleVision myTV = (TeleVision) myProduct; // Casting product object onto tv object
            myTV.setCode(productCode);
            myTV.setDescription("SONY BRAVIA SMART TV KDL43WF663");
            myTV.setPrice(819.00);
            myTV.setProducer("Sony");
            myTV.setScreensize("55\"");
        }

        return myProduct;
    }

}
