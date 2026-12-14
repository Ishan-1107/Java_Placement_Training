//Create Book with ID, title, author and availability. Implement issueBook(), returnBook() and display(). 
// Preventissuing an already-issued book and returning a book that is already available.

package JPT_Day05.Home_Work_Problem;

class Book{
    private int id;
    private String title;
    private String author;
    private boolean availability;

    Book(int id, String t, String a, boolean available){
        this.id = id;
        this.title = t;
        this.author = a;
        this .availability = available;
    }

    void  issueBook(){
        if (availability) {
            availability = false;
            System.out.println("Book issued: " + title);
        } else {
            System.out.println("Book is already issued.");
        }
    }

    void returnBook(){
        if (!availability) {
            availability = true;
            System.out.println("Book returned: " + title);
        } else {
            System.out.println("Book is already available.");
        }
    }

    void dispaly(){
        System.out.println(id+" "+title+" by "+author+ " Available: "+ availability);
    }

}

public class Problem06 {
    public static void main(String arg[]){
        Book b = new Book(1, "Physics", "Mayur", true);
        b.issueBook();
        b.returnBook();
        b.dispaly();
    }
}
