package org.socialApp.service;

import org.socialApp.dao.userProfilesDao;
import org.socialApp.model.userProfile;

public class profileService {

    private final userProfilesDao upd = new userProfilesDao();

    public boolean registerProfile(String userId, String bio, String location, String dob, String profilePicture) {

        userProfile up = new userProfile();

        up.setUserId(userId);
        up.setBio(bio);
        up.setLocation(location);
        up.setDob(dob);
        up.setProfilePicture(profilePicture);
        return upd.userData(up);
    }
    public boolean profileExists(String userId) {
        return upd  .profileExists(userId);
    }
    public String viewProfile(long userId) {
        return upd.getProfile(userId);
    }


}
