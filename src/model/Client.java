 package model;

public class Client extends Utilisateur {
    private int tableNum;

    public Client() {}
    public Client(int id, String nom, String motDePasse, int tableNum) {
        super(id, nom, motDePasse, "client");
        this.tableNum = tableNum;
    }

    public int getTableNum() { return tableNum; }
    public void setTableNum(int tableNum) { this.tableNum = tableNum; }
}