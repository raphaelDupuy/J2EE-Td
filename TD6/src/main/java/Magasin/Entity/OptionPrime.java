package Magasin.Entity;

public class OptionPrime implements Option {

	boolean oui;

	public boolean getOui() {
		return oui;
	}

	public void setOui(boolean oui) {
		this.oui = oui;
	}

	@Override
	public String affiche() {
		if (oui) {
			return "prime oui";
		} else {
			return "prime non";			
		}

	}
	
}
