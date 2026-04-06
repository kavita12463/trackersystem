# 🚀 AI Productivity Tracker

## ⚠️ Note (Important)

Due to a device change, I lost access to my previous GitHub account’s 2FA (Two-Factor Authentication).
Account recovery is in progress and may take up to 2 days.

To continue development without delay, this project has been pushed to a new GitHub account.

---

## 🧠 Overview

An intelligent system that tracks user activity and classifies productivity using behavioral analytics and local AI models.

---

## ⚙️ Tech Stack

* Java (Spring Boot)
* Local AI via Ollama
* Phi-3 model
* REST APIs
* Desktop activity tracking

---

## ✨ Features

* 📊 Real-time activity tracking
* ⏱️ Session detection (active vs idle)
* 🔁 App switching analysis
* 🎯 Focus score calculation
* 🤖 AI-based productivity classification
* 📈 Dashboard visualization

---

## 🧩 How It Works

1. Tracks user activity (keyboard/mouse/app usage)
2. Detects idle time and session switches
3. Sends structured data to local LLM (Phi-3 via Ollama)
4. AI classifies productivity level (Focused / Distracted / Neutral)
5. Displays insights and scores

---

## ⚠️ Known Issue (AI Integration)

```bash
OLLAMA RAW RESPONSE: {"error":"invalid character '\\n' in string literal"}
```

### 🔍 Cause:

* Improper formatting of JSON sent to the local LLM

### ✅ Fix:

* Escape newline characters properly (`\\n`)
* Validate JSON before sending

---

## 🔐 GitHub Issue (Resolved Workaround)

```bash
remote: Permission denied (403)
```

### 🔍 Cause:

* Cached credentials from a different GitHub account
* 2FA access lost due to phone change

### ✅ Temporary Solution:

* Switched to a new GitHub account
* Used Personal Access Token (PAT) for authentication

---

## 🚀 Future Improvements

* 📱 Mobile integration
* ☁️ Optional cloud sync
* 📊 Advanced analytics dashboard
* 🧠 Improved AI accuracy

---

## 📌 Setup Instructions

1. Clone the repository
2. Install Ollama
3. Run:

   ```bash
   ollama run phi3
   ```
4. Start Spring Boot application

---

## 🤝 Contribution

Contributions are welcome!

---

## 📄 License

For educational and research purposes.
