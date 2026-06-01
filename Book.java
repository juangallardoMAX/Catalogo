/**
 * A class that maintains information on a book.
 * This might form part of a larger application such
 * as a library system, for instance.
 *
 * @author (Insert your name here.)
 * @version (Insert your version number here.)
 */
class Book
{
    // The fields.
    private String author;
    private String title;
    private int pages; 
    private int borrewed;

    /**
     * Set the author and title fields when this object
     * is constructed.
     */
    public Book(String bookAuthor, String bookTitle, int bookPages, int bookBorrewed)
    {
        author = bookAuthor;
        title = bookTitle;
        pages = bookPages;
        borrewed = bookBorrewed;
    }
    public String getauthor(){
        return author; 
    }
    public String title(){
        return title; 
    }
    public int getpages(){
        return pages;
    }
    public void borrow(int borrow){
        borrewed = borrow;
    }
    
    public int getBorrowed (){
        return borrewed;
    }
    }
