package com.larana.matching_service.domain.model.events;

public class DonationCreatedEvent {
    private Long donationId;
    private Double latitude;
    private Double longitude;
    private String foodType;

    public DonationCreatedEvent() {}

    public DonationCreatedEvent(Long donationId, Double latitude, Double longitude, String foodType) {
        this.donationId = donationId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.foodType = foodType;
    }

    public Long getDonationId() { return donationId; }
    public void setDonationId(Long donationId) { this.donationId = donationId; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public String getFoodType() { return foodType; }
    public void setFoodType(String foodType) { this.foodType = foodType; }
}
