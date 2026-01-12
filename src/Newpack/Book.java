package Newpack;

public class Book {
    private String title;
    private String author;
    private String isbn;
    protected int totalCopies;
    protected int availableCopies;


    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.totalCopies = 1;
        this.availableCopies = 1;
    }

    {
        System.out.println("New Book created:! ");
    }

    {
        System.out.println("Book info: ");
    }

    public void printInfo(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Total copies: " + totalCopies);
        System.out.println("Available copies: " + availableCopies);
    }

    public void borrowBook(){
        if(availableCopies > 0){
            availableCopies--;
            System.out.println("Book returned successfully");
        }else{
            System.out.println("Book is already borrowed");
        }
    }
    public void returnBook(){
        if (availableCopies < totalCopies){
            availableCopies++;
            System.out.println("Book returned successfully");
        }else{
            System.out.println("All copies are already in the library.");
        }
    }

    public static void libraryRules() {
        System.out.println("Max 3 books can be borrowed per person.");
    }
    public final void bookType(){
        System.out.println("This is a regular book.");
    }




}
