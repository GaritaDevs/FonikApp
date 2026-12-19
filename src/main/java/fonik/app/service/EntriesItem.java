package fonik.app.service;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The type Entries item.
 */
@JsonIgnoreProperties(ignoreUnknown = true)

public class EntriesItem{

	@JsonProperty("senses")
	private List<SensesItem> senses;

	@JsonProperty("forms")
	private List<FormsItem> forms;

	/**
	 * Set senses.
	 *
	 * @param senses the senses
	 */
	public void setSenses(List<SensesItem> senses){
		this.senses = senses;
	}

	/**
	 * Get senses list.
	 *
	 * @return the list
	 */
	public List<SensesItem> getSenses(){
		return senses;
	}

	/**
	 * Set forms.
	 *
	 * @param forms the forms
	 */
	public void setForms(List<FormsItem> forms){
		this.forms = forms;
	}

	/**
	 * Get forms list.
	 *
	 * @return the list
	 */
	public List<FormsItem> getForms(){
		return forms;
	}

	@Override
 	public String toString(){
		return 
			"EntriesItem{" + 
			"senses = '" + senses + '\'' + 
			",forms = '" + forms + '\'' + 
			"}";
		}
}