public class problems {
    public static void main(String[] args) {
        Book book1 =new Book();
        book1.title="Beta";
        book1.auther="ram";
        book1.isbn=32135;
        book1.totalBooks=0;

        book1.returnBook();
        System.out.println(book1.getTotalBooks());

        book1.returnBook();
        System.out.println(book1.getTotalBooks());
        
        book1.returnBook();
        System.out.println(book1.getTotalBooks());

    }
}


class Book {
    String title;
    String auther;
    int  isbn;
    static int totalBooks;

   

    public void returnBook() {
        System.out.println("Book Title"+ title);
        System.out.println("Book Title"+ auther);
        System.out.println("Book Title"+ isbn);
        totalBooks++;
        
    }

     public   void borrowBook() {
        System.out.println("you Borrow the bboks");
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}