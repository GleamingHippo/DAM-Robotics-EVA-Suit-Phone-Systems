package org.damrobotics.evahub.networking;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.fail;

@RunWith(AndroidJUnit4.class)
public class ConnectionManagerTest {

/**
 * This test is a basic test for the disconnect function
 */

    @Test
    public void disconnectWithoutConnectionIsSafe() {
        ZenohManager zenohManager = new ZenohManager();

        ConnectionManager connectionManager = new ConnectionManager(zenohManager, "tcp/127.0.0.1:7447");
        //uses "tcp/127.0.0.1:7447" as a placeholder for these tests alone.

        connectionManager.disconnect();
        assertFalse(zenohManager.ZenohHasAOpenSession());
    }

/**
 * This test tests what happens when the disconnect function is called
 *  twice in a row, to ensure that the error handling works correctly
*/


    public void disconnectCalledSeveralTimes(){


        ZenohManager zenohManager = new ZenohManager();

        ConnectionManager connectionManager = new ConnectionManager(zenohManager, "tcp/127.0.0.1:7447");
        //uses "tcp/127.0.0.1:7447" as a placeholder for these tests alone.

        connectionManager.disconnect();
        connectionManager.disconnect();
        assertFalse(zenohManager.ZenohHasAOpenSession());

    }

}
