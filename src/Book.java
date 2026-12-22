public class Book {
    private String title;
    private String author;
    private boolean borrowed;
    public Book(String title, String author) {
        // 여기에 세 줄을 채워 봐요
        this.title=title;
        this.author = author;
        borrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void borrow(){
        if(borrowed){
            throw new IllegalStateException("이미 대출중임");
        }
        borrowed = true;
    }

    public void returnBook(){
        if(!borrowed){
            throw new IllegalStateException("아직 안빌림");
        }
        borrowed = false;
    }

    @Override
    public String toString() {
        return title + "(" + author + ")";
    }
}
