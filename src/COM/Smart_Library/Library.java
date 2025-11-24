package COM.Smart_Library;
import java.util.*;

public class Library {

    private List<LibraryItem> items =new ArrayList<>();

    public void addItem(LibraryItem item){
        items.add(item);
    }

    public void listItems(){
        if(items.isEmpty()){
            System.out.println("No item found in labrary");
            return;
        }
        items.forEach(LibraryItem::displayDetails);
    }

    public LibraryItem findById(String id){
        return items.stream().filter(i->i.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
