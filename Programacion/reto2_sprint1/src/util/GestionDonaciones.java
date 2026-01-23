package util;

import java.util.ArrayList;

import model.ItemDonation;
import model.MonetaryDonation;

public class GestionDonaciones {
	// Atributos
	private ArrayList<MonetaryDonation> monetaryDonations = new ArrayList<MonetaryDonation>();
	private ArrayList<ItemDonation> itemDonations = new ArrayList<ItemDonation>();

	// Constructor 1
	public GestionDonaciones() {}

	// Getters & setters
	public ArrayList<MonetaryDonation> getMonetaryDonations() {
		return monetaryDonations;
	}

	public void setMonetaryDonations(ArrayList<MonetaryDonation> monetaryDonations) {
		this.monetaryDonations = monetaryDonations;
	}

	public ArrayList<ItemDonation> getItemDonations() {
		return itemDonations;
	}

	public void setItemDonations(ArrayList<ItemDonation> itemDonations) {
		this.itemDonations = itemDonations;
	}

	// Metodos
	public void addMonetaryDonation(MonetaryDonation mD) {
		monetaryDonations.add(mD);
	}
	
	public void removeMonetaryDonation(MonetaryDonation mD) {
		monetaryDonations.remove(mD);
	}
	
	public void addItemDonation(ItemDonation iD) {
		itemDonations.add(iD);
	}
	
	public void removeItemDonation(ItemDonation iD) {
		itemDonations.remove(iD);
	}
}
