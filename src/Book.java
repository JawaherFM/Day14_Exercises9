public class Book extends Product{


    private String author;


    public Book() {

    }

    public Book(String name, double price, String author) {
        super(name, price);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }


    public double getDiscount(){

        if(getPrice() >= 200){
            double dis = getPrice() * 0.50;
            return getPrice() - dis;
        }else{
            double dis = getPrice() * 0.10;
            return getPrice() - dis;
        }

    }

}

