package ejercicio2;

public class Card {

	public String suit;   // el palo
	public String value;  // el valor
	
	public Card (String suit, String value) {
		this.suit = suit;
		this.value = value;
	}
	
	// para que la carta se pueda escribir como texto
	public String toString () {
		return (this.suit+"-"+this.value);
	}
}