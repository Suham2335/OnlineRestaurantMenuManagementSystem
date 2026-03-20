package pojos;
import java.util.ArrayList;
import java.util.List;

public class Category {
	    private int categoryId;
	    private String categoryName;
	    private List<MenuItem> items;

	    //Constructors
	    // Default
	    public Category() {
	        this.categoryId = 0;
	        this.categoryName = "N/A";
	        this.items = new ArrayList<>();
	    }

	    // Parameterized
	    public Category(int categoryId, String categoryName) {
	        this.categoryId = categoryId;
	        this.categoryName = categoryName;
	        this.items = new ArrayList<>();
	    }

	    // Copy
	    public Category(Category c) {
	        this.categoryId = c.categoryId;
	        this.categoryName = c.categoryName;
	        this.items = new ArrayList<>(c.items);
	    }

	    
	    

	    public int getCategoryId() {
			return categoryId;
		}
		public String getCategoryName() {
			return categoryName;
		}
		public List<MenuItem> getItems() {
	        return items;
	    }
		
		
		public void addItem(MenuItem item) {
	        items.add(item);
	    }
		public void setCategoryId(int categoryId) {
			this.categoryId = categoryId;
		}
		public void setCategoryName(String categoryName) {
			this.categoryName = categoryName;
		}

		@Override
		public String toString() {
			return "Category [categoryId=" + categoryId + ", categoryName=" + categoryName + ", items=" + items + "]";
		}
		
         
	   
	}

