package com.android.contacts.compat;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import android.provider.ContactsContract.RawContacts.DefaultAccount.DefaultAccountAndState;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

public class DefaultAccountCompatTest {
    @Test
    public void localIsTheDefaultWithoutAnAccount() {
        final DefaultAccountCompat def =
                DefaultAccountCompat.fromState(DefaultAccountAndState.DEFAULT_ACCOUNT_STATE_LOCAL, null, null);
        assertTrue(def.isSet());
        assertTrue(def.isLocal());
        assertTrue(def.isLocalAllowed());
        assertNull(def.getAccountName());
    }

    @Test
    public void aCloudDefaultKeepsNewContactsOutOfThePhonesStorage() {
        final DefaultAccountCompat def =
                DefaultAccountCompat.fromState(DefaultAccountAndState.DEFAULT_ACCOUNT_STATE_CLOUD, "me", "cloud");
        assertTrue(def.isSet());
        assertFalse(def.isLocal());
        assertFalse(def.isLocalAllowed());
        assertEquals("me", def.getAccountName());
        assertEquals("cloud", def.getAccountType());
    }

    @Test
    public void notSetAndUnknownStatesAreNotSet() {
        assertSame(DefaultAccountCompat.NOT_SET, DefaultAccountCompat.fromState(
                DefaultAccountAndState.DEFAULT_ACCOUNT_STATE_NOT_SET, null, null));
        assertSame(DefaultAccountCompat.NOT_SET, DefaultAccountCompat.fromState(99, "me", "cloud"));
    }

    @Test
    public void beforeAndroid16AnAccountRestrictsNothing() {
        final DefaultAccountCompat def = DefaultAccountCompat.beforeStates("me", "cloud", null, null);
        assertTrue(def.isSet());
        assertFalse(def.isLocal());
        assertTrue(def.isLocalAllowed());
        assertEquals("me", def.getAccountName());
        assertSame(DefaultAccountCompat.NOT_SET, DefaultAccountCompat.beforeStates(null, null, null, null));
    }

    @Test
    public void beforeAndroid16TheMakersNamedStorageIsLocal() {
        final DefaultAccountCompat def =
                DefaultAccountCompat.beforeStates("Phone", "maker.phone", "Phone", "maker.phone");
        assertTrue(def.isLocal());
        assertNull(def.getAccountName());
    }

    @Test
    public void asksOnlyWhereThePhoneCanAnswer() {
        assertTrue(DefaultAccountCompat.canAsk(36, true));
        assertFalse(DefaultAccountCompat.canAsk(36, false));
        assertFalse(DefaultAccountCompat.canAsk(35, true));
    }

    @Test
    public void aNewContactStartsInTheDefaultOrTheFirstAccount() {
        assertEquals("b", DefaultAccountCompat.choose("b", Arrays.asList("a", "b")));
        assertEquals("a", DefaultAccountCompat.choose(null, Arrays.asList("a", "b")));
        assertEquals("a", DefaultAccountCompat.choose("removed", Arrays.asList("a", "b")));
        assertNull(DefaultAccountCompat.choose(null, Collections.emptyList()));
        assertEquals("phone", DefaultAccountCompat.choose("phone", Collections.emptyList()));
    }
}
