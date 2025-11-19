package edu.hei.school;

import java.util.ArrayList;
import java.util.List;

public class Wallet {

    private final String color;
    private double money;
    private final int maxCardHolder;
    private final List<String> cards;
    private double weight;
    private final String brand;

    public Wallet(final String color, final int maxCardHolder, final String brand) {
        this.color = color;
        this.maxCardHolder = maxCardHolder;
        this.brand = brand;
        this.money = 0.0;
        this.cards = new ArrayList<>();
        this.weight = 0.1;
    }

    public double checkMoney() {
        System.out.println("Solde actuel : " + this.money + ".");
        return this.money;
    }

    public void addMoney(final double amount) {
        if (amount > 0) {
            this.money += amount;
            System.out.println(amount + " ajouté. Nouveau solde : " + this.money + ".");
        } else {
            System.out.println("L'ajout doit être un montant positif.");
        }
    }

    public boolean getMoney(final double amount) {
        if (amount > 0 && this.money >= amount) {
            this.money -= amount;
            System.out.println(amount + " retiré. Solde restant : " + this.money + ".");
            return true;
        } else if (amount <= 0) {
            System.out.println("Le retrait doit être un montant positif.");
            return false;
        } else {
            System.out.println("Fonds insuffisants ! Solde : " + this.money + ".");
            return false;
        }
    }

    public boolean addCard(final String cardName) {
        if (this.cards.size() < this.maxCardHolder) {
            this.cards.add(cardName);
            System.out.println(
                    cardName + " ajoutée. Cartes actuelles : "
                            + this.cards.size()
                            + "/" + this.maxCardHolder + ".");
            return true;
        } else {
            System.out.println("Capacité maximale atteinte (" + this.maxCardHolder + ").");
            return false;
        }
    }

    public void lost() {
        this.money = 0.0;
        this.cards.clear();

        System.out.println("\n--- Alerte : Portefeuille perdu ! ---");
        System.out.println(
                "Portefeuille vidé. Solde : "
                        + this.money
                        + " et "
                        + this.cards.size()
                        + " cartes perdues.");
    }

    public String getColor() {
        return color;
    }

    public int getMaxCardHolder() {
        return maxCardHolder;
    }

    public List<String> getCards() {
        return cards;
    }

    public double getWeight() {
        return weight;
    }

    public String getBrand() {
        return brand;
    }
}