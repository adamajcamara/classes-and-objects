public class Book {
    String title;
    String author;
    String content;
    String color;
    int numberOfPages;

        public static void main(String[] args) {

            // Creating an object of the class Book
            Book myBook = new Book();  // This is an object
            myBook.title = "Education is better than silver and gold";
            myBook.author = "Adama J. Camara";
            myBook.content = "About education";
            myBook.color = "White";
            myBook.numberOfPages = 100;

            // Accessing or printing out the myBook object information
            System.out.println();
            System.out.println("------Result---------");
            System.out.println("Title: " + myBook.title);
            System.out.println("Author: " + myBook.author);
            System.out.println("Content: " + myBook.content);
            System.out.println("Color: " + myBook.color);
            System.out.println("Number of pages: " + myBook.numberOfPages);
        }

    }
