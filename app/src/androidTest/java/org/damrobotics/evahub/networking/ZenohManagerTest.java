package org.damrobotics.evahub.networking;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.fail;

@RunWith(AndroidJUnit4.class)
public class ZenohManagerTest {

    @Test
    public void newManagerHasNoOpenSession() {

        ZenohManager manager = new ZenohManager();

        assertFalse(manager.ZenohHasAOpenSession());
    }

    @Test
    public void getSessionThrowsWhenDisconnected(){
        ZenohManager manager = new ZenohManager();

        try {
            manager.getSession();
            fail("Expected IllegalStateException, but none was thrown");

        } catch (IllegalStateException expected) {
            // The expected exception occurred
        }
    }

}
