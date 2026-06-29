class BookIterator{
    private String[] books;
    private int index=0;
    public BookIterator(String[] books){
        this.books=books;
    }
    public boolean hasnext(){
        return index<books.length;
    }
    public String next(){
        return books[index++];
    }
}
public class IteratorPattern {
    public static void main(String[] args) {
        String[] books={"Java","python"};
        BookIterator it=new BookIterator(books);
        while (it.hasnext()){
            System.out.println(it.next());
        }
    }
}
