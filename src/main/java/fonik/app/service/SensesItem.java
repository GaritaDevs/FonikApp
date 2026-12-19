package fonik.app.service;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The type Senses item.
 */
@JsonIgnoreProperties(ignoreUnknown = true)

public class SensesItem{

	@JsonProperty("glosses")
	private List<String> glosses;

	@JsonProperty("tags")
	private List<String> tags;

	/**
	 * Set glosses.
	 *
	 * @param glosses the glosses
	 */
	public void setGlosses(List<String> glosses){
		this.glosses = glosses;
	}

	/**
	 * Get glosses list.
	 *
	 * @return the list
	 */
	public List<String> getGlosses(){
		return glosses;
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
			"SensesItem{" + 
			"glosses = '" + glosses + '\'' + 
			",tags = '" + tags + '\'' + 
			"}";
		}
}