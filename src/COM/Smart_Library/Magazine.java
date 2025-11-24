package COM.Smart_Library;

public class Magazine extends AbstractItem{
    private int issue;
    public Magazine(String id,String title,int issue){
        super(id,title);
        this.issue=issue;
    }

    @Override
    public void displayDetails(){
        System.out.println(" Magazin id"+ getId()+ "  Title : "+getTitle()+ " Issue : "+ issue);
    }
}
