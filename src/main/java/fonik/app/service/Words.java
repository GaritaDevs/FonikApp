package fonik.app.service;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The type Words.
 */
@JsonIgnoreProperties(ignoreUnknown = true)

public class Words{

	@JsonProperty("entries")
	private List<EntriesItem> entries;

	@JsonProperty("edition")
	private String edition;

	@JsonProperty("word")
	private String word;

	/**
	 * Set entries.
	 *
	 * @param entries the entries
	 */
	public void setEntries(List<EntriesItem> entries){
		this.entries = entries;
	}

	/**
	 * Get entries list.
	 *
	 * @return the list
	 */
	public List<EntriesItem> getEntries(){
		return entries;
	}

	/**
	 * Set edition.
	 *
	 * @param edition the edition
	 */
	public void setEdition(String edition){
		this.edition = edition;
	}

	/**
	 * Get edition string.
	 *
	 * @return the string
	 */
	public String getEdition(){
		return edition;
	}

	/**
	 * Set word.
	 *
	 * @param word the word
	 */
	public void setWord(String word){
		this.word = word;
	}

	/**
	 * Get word string.
	 *
	 * @return the string
	 */
	public String getWord(){
		return word;
	}

	@Override
 	public String toString(){
		return 
			"Words{" + 
			"entries = '" + entries + '\'' + 
			",edition = '" + edition + '\'' + 
			",word = '" + word + '\'' + 
			"}";
		}
}