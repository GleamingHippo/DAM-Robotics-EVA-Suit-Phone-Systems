/*
Purpose: Receives ROS-compatible messages from the Zenoh network.

Inputs:
Zenoh session.
RosTopic (including its RosQos configuration).
Appropriate MessageCodec.
Callback to deliver received messages.

Responsibilities:
Generate the subscription key using RosKeyExpr.
Declare and maintain the Zenoh subscription.
Declare and remove ROS liveliness metadata.
Extract publication metadata from incoming message attachments.
Decode incoming CDR-serialized messages.
Maintain an incoming message queue based on QoS history and depth.
Discard the oldest queued message when KEEP_LAST capacity is reached.
Deliver decoded messages through the provided callback.
Release subscription resources when closed.

Outputs:
Decoded Java message objects.
Publication metadata, including sequence information and source timestamps.
Subscription errors.
 */

package org.damrobotics.evahub.ros.transport;

public class RosSubscriber {
}
