package COM.Smart_Library;

public abstract class AbstractItem implements LibraryItem {

    private String id;
    private String title;

    public AbstractItem(String id,String title){
        this.id=id;
        this.title=title;
    }

    public String getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }
}
