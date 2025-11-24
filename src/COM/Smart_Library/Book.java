package COM.Smart_Library;

public  class Book extends AbstractItem{
    private String author;
    public Book(String id ,String title,String author){
        super(id,title);
        this.author=author;
    }
    @Override
    public void  displayDetails(){
        System.out.println("Book id:"+getId()+" Title : "+getTitle()+"  Author: "+ author);

    }
}
