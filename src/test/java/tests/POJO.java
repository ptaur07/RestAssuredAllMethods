package tests;

import com.fasterxml.jackson.annotation.JsonProperty;

public class POJO {

	@JsonProperty("city name")
	private String city;
	
	@JsonProperty("zip code")
	private int zip;

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getZip() {
		return zip;
	}

	public void setZip(int string) {
		this.zip = string;
	}
	
	
	//pojo created for innner data
}
