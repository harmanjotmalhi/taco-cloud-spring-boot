package tacos;

import lombok.Data;

@Data
public class Ingredient {

	private final String id = null;
	private final String name = null;
	private final Type type = null;
	
	public enum Type {
	  WRAP, PROTEIN, VEGGIES, CHEESE, SAUCE
	}
}
