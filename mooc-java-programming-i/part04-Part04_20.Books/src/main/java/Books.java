public class Books{
    private String Title;
    private int pages;
    private int year;

    public Books(String Title, int pages, int year){
        this.Title=Title;
        this.pages = pages;
        this.year = year;
    }

    

    public String getTitle(){
        return Title;
    }

    public int getPages(){
        return pages;
    }

    public int getYear(){
        return year;
    }
}