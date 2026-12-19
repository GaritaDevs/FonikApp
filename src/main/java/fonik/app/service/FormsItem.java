package fonik.app.service;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The type Forms item.
 */
@JsonIgnoreProperties(ignoreUnknown = true)

public class FormsItem{

	@JsonProperty("form")
	private String form;

	@JsonProperty("tags")
	private List<String> tags;

	/**
	 * Set form.
	 *
	 * @param form the form
	 */
	public void setForm(String form){
		this.form = form;
	}

	/**
	 * Get form string.
	 *
	 * @return the string
	 */
	public String getForm(){
		return form;
	}

	/**
	 * Set tags.
	 *
	 * @param tags the tags
	 */
	public void setTags(List<String> tags){
		this.tags = tags;
	}

	/**
	 * Get tags list.
	 *
	 * @return the list
	 */
	public List<String> getTags(){
		return tags;
	}

	@Override
 	public String toString(){
		return 
			"FormsItem{" + 
			"form = '" + form + '\'' + 
			",tags = '" + tags + '\'' + 
			"}";
		}
}