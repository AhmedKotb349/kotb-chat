# 💬 Kotb Chat — Real-Time Multi-Client Chat (Java & JavaFX)

A multithreaded TCP chat application: a socket server that broadcasts every message to all connected clients, and a JavaFX desktop client with a built-in private-notes feature and dark mode.

## ✨ Features

- **Real-time group chat** — a server on port `5000` starts one thread per client and broadcasts each message to everyone
- **3 JavaFX screens** — Login (username + server address) → Chat → Notes
- **Private notes** — save a note with an optional password, and read another user's notes by entering their username and password
- **Dark mode** toggle on every screen
- **Persistence** — chat history is appended to `chat.txt`; notes are saved per user in `<username>_notes.txt`

## 🧱 Architecture

```
App                  JavaFX entry point (screen switching + dark mode)
ServerMain           Accepts connections and broadcasts messages
ClientThread         One thread per client: reads incoming messages
FileStorageService   Saves the chat history and the notes
UserSession          Keeps the logged-in username
Primary / Secondary / Tertiary Controller   Login · Chat · Notes screens
```

The class diagram is in the [uml-portfolio](https://github.com/AhmedKotb349/uml-portfolio) repo (`Note App UML`).

## 🛠️ Tech Stack

`Java 11` · `JavaFX 13` · `Maven` · `Socket Programming` · `Multithreading` · `FXML`

## ▶️ Run it

1. **Start the server** — run the `ServerMain` class from your IDE
2. **Start a client** (repeat for each user):
   ```bash
   mvn javafx:run
   ```
3. On the login screen enter a username and the server address (`localhost` if the server runs on the same machine)

## ⚠️ Scope

This is a learning project: messages travel over plain TCP without authentication or encryption, and note passwords are stored as plain text. Fine for coursework — not meant for production use.

---

Built by **[Ahmed Kotb](https://github.com/AhmedKotb349)** · [Portfolio](https://ahmedkotb349.github.io) · [LinkedIn](https://www.linkedin.com/in/ahmedkotb349)
