import { Client } from "@stomp/stompjs";
import { useEffect, useRef, useState } from "react";
import SockJS from "sockjs-client";

const WebSocket = () => {
  const [messages, setMessages] = useState({});
  const [name, setName] = useState({
    userId: 1,
    message: "",
    type: "TEXT",
  });
  const stompClientRef = useRef(null);

  //   useEffect(() => {
  //   const stompClient = new Client({
  //     // Use the native browser WebSocket instead of SockJS
  //     brokerURL: 'ws://localhost:8080/ws',

  //     // If your backend still REQUIRES SockJS, you'd use this factory:
  //     // webSocketFactory: () => new SockJS("http://localhost:8080/ws"),

  //     reconnectDelay: 5000,
  //     onConnect: () => {
  //       console.log("Connection Established");
  //       stompClient.subscribe("/topic/group/1", (response) => {
  //         setMessages(JSON.parse(response.body));
  //       });
  //     },
  //   });

  //   stompClient.activate();
  //   stompClientRef.current = stompClient;

  //   return () => stompClient.deactivate();
  // }, []);

  useEffect(() => {
    const socket = new SockJS("http://localhost:7676/ws");
    const stompClient = new Client({
      webSocketFactory: () => socket,
      reconnectDelay: 5000,
      debug: (str) => {
        console.log(str);
      },
      onConnect: () => {
        console.log("Connection Established");
        stompClient.subscribe("/topic/group/1", (response) => {
          console.log("Received message:", response.body);
          setMessages((prev) => ({ ...prev, ...JSON.parse(response.body) }));
        });
      },
      onStompError: (frame) => {
        console.error("Broker reported error: " + frame.headers["message"]);
        console.error("Additional details: " + frame.body);
      },
    });

    stompClient.activate();
    stompClientRef.current = stompClient;

    return () => {
      stompClient.deactivate();
    };
  }, []);

  const sendMessage = () => {
    const stompClient = stompClientRef.current;
    if (stompClient && stompClient.connected) {
      console.log("Sending message:", name);
      stompClient.publish({
        destination: "/app/sendMessage/1",
        body: JSON.stringify(name),
      });
    } else {
      console.error("Stomp client is not connected");
    }
  };

  return (
    <div>
      <div>
        <input
          type="text"
          placeholder="Enter your name"
          value={name.message}
          onChange={(e) =>
            setName((prev) => ({ ...prev, message: e.target.value }))
          }
        />
        <button onClick={sendMessage}>Send</button>
        {/* <p>{messages}</p> */}
      </div>
    </div>
  );
};

export default WebSocket;
