package model;

public class Expiry {


    private final long expiryTime;
    private final String owner;

    public Expiry(long expiryTime, String owner) {
        this.expiryTime = expiryTime;
        this.owner = owner;
    }

    public long getExpiryTime() {
        return expiryTime;
    }


    public String getOwner() {
        return owner;
    }





}
