package org.socialApp.model;

public class userProfile {

    public userProfile() {
    }
private String profileId;
    private String userId;
    private String bio;
    private String location;
    private String dob;
    private String profilePicture;

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public String getUserId() {
        return userId;
    }

    public String getProfileId() {
        return profileId;
    }

    public String getBio() {
        return bio;
    }

    public String getLocation() {
        return location;
    }

    public String getDob() {
        return dob;
    }

    public String getProfilePicture() {
        return profilePicture;
    }
}