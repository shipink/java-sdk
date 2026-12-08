package io.shipink.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Card {
    private String id;
    private String type;
    private String name;
    private String cardNumber;
    private String expireYear;
    private String expireMonth;
    private String holderName;
    @JsonProperty("default")
    private Boolean isDefault;

    /** Pass as ShipmentCreateRequest.setCardId on Shipink agreements. */
    public String getId() {
        return id;
    }

    public Card setId(String id) {
        this.id = id;
        return this;
    }

    public String getType() {
        return type;
    }

    public Card setType(String type) {
        this.type = type;
        return this;
    }

    public String getName() {
        return name;
    }

    public Card setName(String name) {
        this.name = name;
        return this;
    }

    /** Masked. */
    public String getCardNumber() {
        return cardNumber;
    }

    public Card setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
        return this;
    }

    public String getExpireYear() {
        return expireYear;
    }

    public Card setExpireYear(String expireYear) {
        this.expireYear = expireYear;
        return this;
    }

    public String getExpireMonth() {
        return expireMonth;
    }

    public Card setExpireMonth(String expireMonth) {
        this.expireMonth = expireMonth;
        return this;
    }

    public String getHolderName() {
        return holderName;
    }

    public Card setHolderName(String holderName) {
        this.holderName = holderName;
        return this;
    }

    public Boolean isDefault() {
        return isDefault;
    }

    public Card setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }
}
