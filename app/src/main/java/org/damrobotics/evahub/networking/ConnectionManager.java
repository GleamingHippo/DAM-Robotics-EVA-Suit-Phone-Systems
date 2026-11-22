/*

Purpose: Manage the higher-level connection lifecycle and recovery behavior.
ConnectionManager decides when to establish, retry, and recover connections.

Inputs:
Router endpoint configuration.
Connection timeout settings.
Connection events from ZenohManager.

Outputs:
Current connection state.
Connection-success notifications.
Connection-failure notifications.
Reconnection attempts and results.

Responsibilities:
Initiate connections.
Detect unexpected disconnects.
Attempt reconnection.
Apply retry/backoff policies.
Notify other components when connectivity changes.

 */

package org.damrobotics.evahub.networking;

import io.zenoh.Config;

//TODO: endpoint validation, connection-loss detection, and automatic reconnection

public final class ConnectionManager {

    private final ZenohManager zenohManager;
    private final String routerEndpoint;
    private static final boolean MULTICAST_ENABLED = false; //This is just pulled up here to make it easier to find, we shouldn't need to use it
    public ConnectionManager(ZenohManager zenohManager, String routerEndpoint) {
        this.zenohManager = zenohManager;
        this.routerEndpoint = routerEndpoint;
    }

    public void connect() throws Exception{
        Config config = Config.fromJson5("{"
                + "mode: 'client',"
                + "connect: { endpoints: ['" + routerEndpoint + "'] },"
                + "scouting: { multicast: { enabled: " + MULTICAST_ENABLED + " } }"
                + "}"
        );

        zenohManager.connect(config);
    }

    public void disconnect(){
        zenohManager.close();
    }

}
