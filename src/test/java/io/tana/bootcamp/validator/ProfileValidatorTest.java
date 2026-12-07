package io.tana.bootcamp.validator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProfileValidatorTest {

    private final User withNotifications = new User("Amina", new Settings(true));
    private final User withoutSettings = new User("Brian", null);
    private final User withoutNotifications = new User("Chebet", new Settings(null));
    private final User notificationsOff = new User("Dennis", new Settings(false));

    @Test
    void returnsTrueWhenNotificationsIsOn() {
        assertTrue(ProfileValidator.isNotified(withNotifications));
    }

    @Test
    void returnsFalseWhenThereAreNoSettings() {
        assertFalse(ProfileValidator.isNotified(withoutSettings));
    }

    @Test
    void returnsFalseWhenNotificationsIsMissing() {
        assertFalse(ProfileValidator.isNotified(withoutNotifications));
    }

    @Test
    void returnsFalseWhenNotificationsIsOff() {
        assertFalse(ProfileValidator.isNotified(notificationsOff));
    }

    @Test
    void returnsFalseWhenUserIsNull() {
        assertFalse(ProfileValidator.isNotified(null)); 
    }
        
    @Test 
    void returnsNotSetWhenNotificationsIsMissing() {
        assertTrue(ProfileValidator.notificationLabel(withoutNotifications).equals("not set"));
    }   

    @Test 
    void returnsNotSetWhenUserIsNull() {
        assertTrue(ProfileValidator.notificationLabel(null).equals("not set"));
    }

    @Test
    void returnsOnWhenNotificationsIsOn() {
        assertTrue(ProfileValidator.notificationLabel(withNotifications).equals("on"));     
    }   
    @Test
    void returnsOffWhenNotificationsIsOff() {
        assertTrue(ProfileValidator.notificationLabel(notificationsOff).equals("off")); 
    }

    @Test
    void returnsNotSetWhenThereAreNoSettings() {
        assertTrue(ProfileValidator.notificationLabel(withoutSettings).equals("not set"));
    }



}
