package edu.hei.school;

public final class Main {

    private Main() {
    }

    public static void main(final String[] args) {
        System.out.println("## 1. Initialisation du portefeuille");
        final Wallet myWallet = new Wallet("Noir", 3, "MinimalistCo");
        System.out.println("Portefeuille créé : " + myWallet.getBrand()
                + ", Couleur : " + myWallet.getColor());
        myWallet.checkMoney();
        System.out.println("--------------------");

        System.out.println("## 2. Ajout de fonds et de cartes");
        myWallet.addMoney(150.75);
        myWallet.addCard("Visa Gold");
        myWallet.addCard("MasterCard Debit");
        myWallet.addCard("Carte Fidélité");
        myWallet.addCard("Carte de Bibliothèque");
        System.out.println("--------------------");

        System.out.println("## 3. Dépenses");
        myWallet.checkMoney();
        myWallet.getMoney(50.0);
        myWallet.getMoney(200.0);
        System.out.println("--------------------");

        System.out.println("## 4. Perte du Portefeuille");
        myWallet.lost();
        myWallet.checkMoney();
        System.out.println("Cartes restantes : " + myWallet.getCards());
    }
}