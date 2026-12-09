//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       Book book1 = new Book();
       book1.setName("jsman");
       book1.setAuthor("jawaher");
       book1.setPrice(33);
       System.out.println("Book Name:  "+book1.getName()+" Author: "+book1.getAuthor()+" , Price = "+book1.getPrice());

        Book book2 = new Book("name book 1",72,"creastena");
        System.out.println("Book Name:  "+book2.getName()+" Author: "+book2.getAuthor()+" , Price = "+book2.getPrice());

        Book book3 = new Book("name of book 3",400,"wdkbob");
        System.out.println("Book Name:  "+book3.getName()+" Author: "+book3.getAuthor()+" , Price = "+book3.getPrice());

        System.out.println();
        System.out.println("Discount: 50% if price more than 200,  other price Discount: 10% ");
        System.out.println();
        System.out.println("Price After Discount on Book 1: "+book1.getDiscount());
        System.out.println("Price After Discount on Book 2: "+book2.getDiscount());
        System.out.println("Price After Discount on Book 3: "+book3.getDiscount());



        System.out.println("**********************************************");


        Movie movie1 = new Movie();
        movie1.setName("Hunger Game");
        movie1.setDirector("hbkxx");
        movie1.setPrice(60);
        System.out.println("Movie Name: "+movie1.getName()+" Director: "+movie1.getDirector()+" Ticket Price = "+movie1.getPrice());


        Movie movie2 = new Movie("move name 2: ",49,"njuebj");
        System.out.println("Movie Name: "+movie2.getName()+" Director: "+movie2.getDirector()+" Ticket Price = "+movie2.getPrice());


        Movie movie3 = new Movie("moove name 3",55,"ijvnjbdk");
        System.out.println("Movie Name: "+movie3.getName()+" Director: "+movie3.getDirector()+" Ticket Price = "+movie3.getPrice());

        System.out.println();
        System.out.println("Discount: 15% ");
        System.out.println();
        System.out.println("Price After Discount on Movie 1: "+movie1.getDiscount());
        System.out.println("Price After Discount on Movie 2: "+movie2.getDiscount());
        System.out.println("Price After Discount on Movie 3: "+movie3.getDiscount());





    }
}