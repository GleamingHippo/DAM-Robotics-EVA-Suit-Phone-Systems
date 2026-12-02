/*
Purpose: Handles ROS 2 Quality of Service compatibility.
Important because ROS 2 has QoS policies that affect whether messages are delivered and retained.

Inputs:
Reliability policy.
Durability policy.
History policy.
History depth.
Liveliness policy.

Outputs:
Corresponding Zenoh publisher/subscriber configuration.
The QoS representation required in ROS liveliness metadata.
Validation results when a requested policy isn't supported.
*/


package org.damrobotics.evahub.ros;

import java.util.Objects;

import io.zenoh.pubsub.PublisherOptions;
import io.zenoh.qos.CongestionControl;
import io.zenoh.qos.Reliability;

public final class RosQos {

    public enum Reliability {
        RELIABLE,
        BEST_EFFORT
    }

    /**
     * This determines memory limitations for the data que
     * <p>
     * -Reliable will not drop the message (Good for important stuff)
     * -Best effort will drop it when memory starts getting limited (Good for things that don't matter as much, like the camera feed)
     * <p>
     */


    public enum Durability {
        VOLATILE,
        TRANSIENT_LOCAL
    }

    /**
     * Determines if new subscribers should receive the cach of old messages to be caught up.
     */

    public enum History {
        KEEP_LAST,
        KEEP_ALL
    }

    /**
     * Determines how many messages are retained
     *<p>
     * KEEP_LAST: Retain up to the specified depth, discarding older messages when necessary.
     * KEEP_ALL: Retain all pending messages, subject to resource limitations.
     * <p>
     */

    public enum Liveliness {
        AUTOMATIC,
        MANUAL_BY_TOPIC
    }

    /**
     * Determines if topic is still active (MANUAL_BY_TOPIC is not supported by Zenoh soooo just gonna use Auto)
     */

    private final Reliability reliability;
    private final Durability durability;
    private final History history;
    private final int depth;
    private final Liveliness liveliness;

    public RosQos(
            Reliability reliability,
            Durability durability,
            History history,
            int depth,
            Liveliness liveliness
    ) {
        this.reliability = Objects.requireNonNull(reliability);
        this.durability = Objects.requireNonNull(durability);
        this.history = Objects.requireNonNull(history);
        this.depth = depth;
        this.liveliness = Objects.requireNonNull(liveliness);

        validateSupportedPolicies();
    }

    public Reliability getReliability() {
        return reliability;
    }

    public Durability getDurability() {
        return durability;
    }

    public History getHistory() {
        return history;
    }

    public int getDepth() {
        return depth;
    }

    public Liveliness getLiveliness() {
        return liveliness;
    }


    private void validateSupportedPolicies() {

        if (depth < 0) {
            throw new IllegalArgumentException(
                    "Depth cannot be negative");
        }

        if (history == History.KEEP_LAST && depth == 0) {
            throw new IllegalArgumentException(
                    "KEEP_LAST requires a positive history depth");
        }

        if (liveliness == Liveliness.MANUAL_BY_TOPIC) {
            throw new UnsupportedOperationException(
                    "MANUAL_BY_TOPIC is not supported. Use AUTOMATIC");
        }

        if (durability == Durability.TRANSIENT_LOCAL) {
            throw new UnsupportedOperationException(
                    "TRANSIENT_LOCAL is not currently implemented. Use VOLATILE");
        }

        if (history == History.KEEP_ALL) {
            throw new UnsupportedOperationException(
                    "KEEP_ALL is not currently implemented. Use KEEP_LAST");
        }
    }

    public PublisherOptions toPublisherOptions() {
        PublisherOptions options = new PublisherOptions();

        if (reliability == Reliability.RELIABLE) {
            options.setReliability(io.zenoh.qos.Reliability.RELIABLE);
        } else {
            options.setReliability(io.zenoh.qos.Reliability.BEST_EFFORT);
        }

        options.setCongestionControl(CongestionControl.DROP);

        return options;
    }

}
