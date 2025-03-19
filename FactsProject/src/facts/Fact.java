package facts;

/**
 * represents a fact with an author, type, and text content
 * it has getters and setters to retrieve and modify these
 */

public class Fact {

	private String author; // the person who provided (or is associated) with the fact
	private String type; // the category or type of the fact
	private String text; // the actual fact content

	/**
	 * default contructor, initializes an empty fact object
	 */
	public Fact() {
		// no initialization
	}

	/**
	 * gets the author of the fact
	 * @return author of the fact 
	 */
	public String getAuthor() {
		return author;
	}

	/**
	 * sets the author of the fact
	 * @param author to set
	 */
	public void setAuthor(String author) {
		this.author = author;
	}

	/**
	 *  gets the type of the fact
	 *  @return the type of the fact
	 */
	public String getType() {
		return type;
	}

	/**
	 * sets the type of the fact
	 * @param type to set
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * gets the text content of the fact
	 * @return the text content of the fact
	 */
	public String getText() {
		return text;
	}

	/**
	 * sets the text content of the fact
	 * @param test content to set
	 */
	public void setText(String text) {
		this.text = text;
	}
}

