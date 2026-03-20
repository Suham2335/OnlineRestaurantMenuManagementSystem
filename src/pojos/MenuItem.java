package pojos;

public class MenuItem {
	    private int itemId;
	    private String name;
	    private String description;
	    private double price;
	    private boolean available;
	    private int categoryId;

	   //Constructors
	    public MenuItem() {
	        this.itemId = -1;
	        this.name = null;
	        this.description = null;
	        this.price = -1;
	        this.available = false;
	    }
	    public MenuItem(int itemId, String name, String description, double price, boolean available) {
	        this.itemId = itemId;
	        this.name = name;
	        this.description = description;
	        this.price = price;
	        this.available = available;
	    }
	    public MenuItem(MenuItem mi) {
	        this.itemId = mi.itemId;
	        this.name = mi.name;
	        this.description = mi.description;
	        this.price = mi.price;
	        this.available = mi.available;
	    }

	    //Getters
	    public int getItemId() {
	    	return itemId;
	    	}
	    public String getName() {
	    	return name; 
	    	}
	    public String getDescription() { 
	    	return description;
	    	}
	    public double getPrice() {
	    	return price;
	    	}
	    public boolean isAvailable() { 
	    	return available; 
	    	}
	    public int getCategoryId() {
	        return categoryId;
	    }
	    
	    //Setters
	    public void setItemId(int itemId) { 
	    	this.itemId = itemId;
	    	}
	    public void setName(String name) {
	    	this.name = name; 
	    	}
	    public void setDescription(String description) {
	    	this.description = description;
	    	}
	    public void setPrice(double price) { 
	    	this.price = price; 
	    	}
	    public void setAvailable(boolean available) { 
	    	this.available = available;
	    	}
	    public void setCategoryId(int categoryId) {
	        this.categoryId = categoryId;
	    }

		@Override
		public String toString() {
			return "MenuItem [itemId=" + itemId + ", name=" + name + ", description=" + description + ", price=" + price
					+ ", available=" + available + "]";
		}
	    
	}

